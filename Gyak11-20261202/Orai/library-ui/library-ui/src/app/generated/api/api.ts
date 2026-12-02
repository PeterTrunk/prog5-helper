export * from './authors.service';
import { AuthorsService } from './authors.service';
export * from './bookController.service';
import { BookControllerService } from './bookController.service';
export * from './genreConroller.service';
import { GenreConrollerService } from './genreConroller.service';
export const APIS = [AuthorsService, BookControllerService, GenreConrollerService];
