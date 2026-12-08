import {Component} from '@angular/core';
import {RouterLink} from "@angular/router";

@Component({
  selector: 'app-header',
  imports: [
    RouterLink
  ],
  templateUrl: './header.html',
  styleUrl: './header.css',
})
export class Header {
  //Jelenjen meg a title a header-ben
  title = 'Listázó alkalmazás: <NEPTUN-KÓD>';
}
