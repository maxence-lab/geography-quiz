import { Routes } from '@angular/router';

export const routes: Routes = [
  { path: '', loadComponent: () => import('./features/home/home').then(m => m.HomeComponent) },
  { path: 'quiz/setup', loadComponent: () => import('./features/quiz-setup/quiz-setup').then(m => m.QuizSetupComponent) },
  { path: 'quiz/play/:quizId', loadComponent: () => import('./features/quiz-play/quiz-play').then(m => m.QuizPlayComponent) },
  { path: 'quiz/result/:quizId', loadComponent: () => import('./features/quiz-result/quiz-result').then(m => m.QuizResultComponent) },
  { path: '**', redirectTo: '' }
];
