import { Component, OnInit } from '@angular/core';
import { FlatTreeControl } from '@angular/cdk/tree';
import { MatTreeFlatDataSource, MatTreeFlattener } from '@angular/material/tree';
import { TreeNode } from 'src/app/shared/interfaces/tree-node';
import { ActivatedRoute, Router } from '@angular/router';


/**
 * Food data with nested structure.
 * Each node has a name and an optional list of children.
 */


const TREE_DATA: TreeNode[] = [
  /*
  {
    name: 'Gestion des accès',
    level: 0,
    route: '/gestion-permissions',
    children: [
      {
        name: 'Gestion des permissions',
        route: '/gestion-permissions',
        level: 1,
      },
      {
        name: 'Gestion des utilisateurs',
        route: '/gestion-users',
        level: 1,
      },
      
      {
        name: 'Gestion des rôles',
        route: '/gestion-roles',
        level: 1,
      }
      
    ],
  },
  */
  {
    name: 'Gestion des permissions',
    route: '/permission-management',
    level: 0,
  },
  {
    name: 'Gestion des utilisateurs',
    route: '/user-management',
    level: 0,
  },
  {
    name: 'Gestion des technologies',
    route: '/skill-management',
    level: 0,
  },
  /*
  {
    name: 'Gestion des fonctions',
    route: '/function-management',
    level: 0,
  },
  */

  {
    name: 'Gestion des agences',
    route: '/agency-management',
    level: 0,
  },

];

/** Flat node with expandable and level information */
interface FlatNode {
  expandable: boolean;
  name: string;
  level: number;
  route?: string
}



@Component({
    selector: 'app-parametrage',
    templateUrl: './parametrage.component.html',
    styleUrls: ['./parametrage.component.css'],
    standalone: false
})

export class ParametrageComponent implements OnInit {

  activeLink: string = '/parametrage/permission-management'; // Lien actif par défaut

  private _transformer = (node: TreeNode, level: number) => {
    return {
      expandable: !!node.children && node.children.length > 0,
      name: node.name,
      level: level,
    };
  };

  treeControl = new FlatTreeControl<FlatNode>(
    node => node.level,
    node => node.expandable,
  );

  treeFlattener = new MatTreeFlattener(
    this._transformer,
    node => node.level,
    node => node.expandable,
    node => node.children,
  );

  dataSource = new MatTreeFlatDataSource(this.treeControl, this.treeFlattener);

  constructor(private _router: Router, private activatedRoute: ActivatedRoute) {

    this.dataSource.data = TREE_DATA;

  }
  hasChild = (_: number, node: FlatNode) => node.expandable;

  ngOnInit(): void {
  
  }

  getHome() {
    return this._router.navigate([this.activeLink]);
  }

  onNodeClick(selectedNode: FlatNode) {
    const additionnalRoute = this.findNodeByRoute(this.dataSource.data, selectedNode);
    let finalRoute = "/setting" + additionnalRoute;
    if (additionnalRoute) {
      this._router.navigate([finalRoute]);
    } else {

    }
  }

  findNodeByRoute(nodes: TreeNode[], selectedNode: FlatNode): string {
    for (const node of nodes) {
      if (node.name === selectedNode.name && node.level === selectedNode.level) {
        return node.route;
      }
      if (node.children) {
        const childRoute = this.findNodeByRoute(node.children, selectedNode);
        if (childRoute) {
          return childRoute;
        }
      }
    }
    return "";
  }


  setActiveLink(link: string) {
    this.activeLink = link;
  }

}

