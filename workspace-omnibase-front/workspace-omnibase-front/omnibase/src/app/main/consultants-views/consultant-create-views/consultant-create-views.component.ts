import { Component, OnInit } from '@angular/core';
import { FormControl, FormGroup, FormGroupDirective, NgForm, Validators } from '@angular/forms';
import { MyErrorStateMatcher } from 'src/app/shared/services/utils/error-matcher/my-error-state-matcher';


@Component({
    selector: 'app-consultant-create-views',
    templateUrl: './consultant-create-views.component.html',
    styleUrls: ['./consultant-create-views.component.css'],
    standalone: false
})
export class ConsultantCreateViewsComponent implements OnInit {
  submitted = false;
  matcher = new MyErrorStateMatcher();

  formControl = new FormGroup({
    firstName: new FormControl('', [Validators.required]),
    lastName: new FormControl('', [Validators.required]),

    email: new FormControl('', [
      Validators.pattern('^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-z]+$'),
      Validators.required,
    ]),
    phone: new FormControl('', [
      Validators.required,
      Validators.minLength(10),
      Validators.maxLength(10),
      Validators.pattern(/^([0-9]*)$/),
    ]),
    address: new FormControl('', [Validators.required]),
    manager: new FormControl('', [Validators.required]),


    client: new FormControl(''),
    technologie: new FormControl('', [Validators.required]),
    consultantPhoto: new FormControl(null, [Validators.required]),
  });


  nomFichier = 'Choisir votre fichier';
  nomFichierContrat = 'Choisir votre fichier';
  imageData: any;


  managerList = [{
    id: 1,
    libelle: "Monica Faria"
  },

  {
    id: 2,
    libelle: "Simo Benjelloun"
  },
  {
    id: 3,
    libelle: "Aurélie Mayaud"
  },
  {
    id: 4,
    libelle: "Johann Dromer"
  },
  {
    id: 5,
    libelle: "Xavier Callens"
  }

  ];


  clientList = [{
    id: 1,
    libelle: "Canal Plus"
  },
  {
    id: 2,
    libelle: "Les Furets"
  },
  {
    id: 3,
    libelle: "TF1"
  },
  {
    id: 4,
    libelle: "Elis"
  },
  {
    id: 5,
    libelle: "La Redoute"
  },
  {
    id: 6,
    libelle: "BNP Paribas"
  },
  {
    id: 7,
    libelle: "Place des tendances"
  }
  ];

  technologieList = [{
    id: 1,
    libelle: "Java"
  },
  {
    id: 2,
    libelle: "Spring"
  },
  {
    id: 3,
    libelle: "Angular"
  },
  {
    id: 4,
    libelle: "Elasticsearch"
  },
  {
    id: 5,
    libelle: "PostgreSQL"
  },
  {
    id: 6,
    libelle: "Javascript"
  },
  {
    id: 7,
    libelle: "Struts"
  },

  {
    id: 8,
    libelle: "ReactJS"
  },
  {
    id: 9,
    libelle: "Azure"
  },
  {
    id: 10,
    libelle: "VueJS"
  }
  ];

  constructor() { }

  ngOnInit(): void {
  }


  onSubmit() {
    this.submitted = true;

    // stop here if form is invalid
    if (this.formControl.invalid) {
      return;
    }
  }

  processFilePhoto(event: any, doc?: any) {

    const reader = new FileReader();
    const file = event.target.files[0];
    let fileData;
    reader.onload = (readerEvent) => {
      const data = (readerEvent.target as any).result;
      this.nomFichier = file.name;
      this.imageData = data;
      const fileDatas = file.name.split('.');
      fileData = {
        fileName: fileDatas[0] ? fileDatas[0].replace(/ /g, '_') : '',
        extension: fileDatas[fileDatas.length - 1],
        fileBase64: data.split(',')[1],
      };
      this.setFileData(fileData, 'photo');
      event.stopPropagation();
    };

    reader.readAsDataURL(event.target.files[0]);
    event.preventDefault();

  }


  setFileData(data: any, type?: string) {
    this.formControl.controls.consultantPhoto.patchValue(data);
  }

}

