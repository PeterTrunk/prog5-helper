import {Component, OnInit, signal} from '@angular/core';
import {CommonModule} from "@angular/common";
import {CourseService} from "../../core/services/course.service";
import { CourseDto } from '../../core/model/course.model';

@Component({
  selector: 'app-course-list',
  imports: [CommonModule],
  templateUrl: './course-list.component.html',
  styleUrl: './course-list.component.css',
})
export class CourseListComponent implements OnInit {

  readonly courses = signal<CourseDto[]>([]);

  constructor(private courseService: CourseService) {
  }

  ngOnInit(): void {

    this.courseService.listCourses().subscribe(data => this.courses.set(data));
  }
}
