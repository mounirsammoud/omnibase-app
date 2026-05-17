export interface TreeNode {
    name: string;
    route: string; // Ajoutez la propriété "route" pour définir le lien
    level?: number;
    children?: TreeNode[],
    expandable?: boolean
  }

