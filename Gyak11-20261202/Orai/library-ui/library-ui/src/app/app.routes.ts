import { Routes } from '@angular/router';
import { AuthorsPage } from './authors-page/authors-page';

export const routes: Routes = [
  {path:'authors',component:AuthorsPage},
  {path:'', redirectTo:'authors',pathMatch:'full'}
];
