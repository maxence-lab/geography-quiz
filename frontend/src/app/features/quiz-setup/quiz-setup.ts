import { Component, inject, signal } from '@angular/core';
import { Router } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { QuizService } from '../../services/quiz.service';

@Component({
  selector: 'app-quiz-setup',
  standalone: true,
  imports: [FormsModule],
  template: `
    <div class="setup">
      <h2>Configure your quiz</h2>

      <div class="field">
        <label>Type</label>
        <select [(ngModel)]="type">
          <option value="CAPITALS">Capitals</option>
        </select>
      </div>

      <div class="field">
        <label>Difficulty</label>
        <select [(ngModel)]="difficulty">
          <option value="EASY">Easy</option>
          <option value="MEDIUM">Medium</option>
          <option value="HARD">Hard</option>
        </select>
      </div>

      <div class="field">
        <label>Questions (5–50)</label>
        <input type="number" [(ngModel)]="questionCount" min="5" max="50" />
      </div>

      @if (error()) {
        <p class="error">{{ error() }}</p>
      }

      <button class="btn-primary" (click)="start()" [disabled]="loading()">
        {{ loading() ? 'Starting…' : 'Start' }}
      </button>
    </div>
  `,
  styles: [`
    .setup { max-width: 400px; margin: 3rem auto; padding: 2rem; }
    h2 { margin-bottom: 2rem; }
    .field { margin-bottom: 1.5rem; display: flex; flex-direction: column; gap: 0.5rem; }
    label { font-weight: 600; }
    select, input { padding: 0.5rem; border: 1px solid #d1d5db; border-radius: 6px; font-size: 1rem; }
    .btn-primary {
      width: 100%; padding: 0.75rem; background: #3b82f6;
      color: white; border: none; border-radius: 8px; font-size: 1rem; cursor: pointer;
    }
    .btn-primary:hover:not(:disabled) { background: #2563eb; }
    .btn-primary:disabled { opacity: 0.6; cursor: not-allowed; }
    .error { color: #dc2626; margin-bottom: 1rem; }
  `]
})
export class QuizSetupComponent {
  private quizService = inject(QuizService);
  private router = inject(Router);

  type = 'CAPITALS';
  difficulty = 'EASY';
  questionCount = 10;
  loading = signal(false);
  error = signal('');

  start(): void {
    this.loading.set(true);
    this.error.set('');
    this.quizService.startQuiz({ type: this.type, difficulty: this.difficulty, questionCount: this.questionCount })
      .subscribe({
        next: (result) => this.router.navigate(['/quiz/play', result.quizId]),
        error: (err) => {
          this.error.set(err.error?.error ?? 'Failed to start quiz.');
          this.loading.set(false);
        }
      });
  }
}
