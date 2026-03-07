import { Component, inject, OnInit, signal, computed } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { QuizService } from '../../services/quiz.service';
import { Quiz, QuizQuestion } from '../../models/quiz.model';

@Component({
  selector: 'app-quiz-play',
  standalone: true,
  template: `
    @if (loading()) {
      <p class="center">Loading…</p>
    } @else if (quiz()) {
      <div class="play">
        <div class="progress">
          Question {{ currentIndex() + 1 }} / {{ quiz()!.questions.length }}
        </div>

        @let q = currentQuestion();
        @if (q) {
          <div class="question">
            <h2>What is the capital of <strong>{{ q.targetCountryName }}</strong>?</h2>
            <div class="choices">
              @for (choice of q.choices; track choice) {
                <button
                  class="choice"
                  [class.selected]="selectedAnswer() === choice"
                  [disabled]="q.answered || submitting()"
                  (click)="select(choice)">
                  {{ choice }}
                </button>
              }
            </div>
            @if (!q.answered) {
              <button class="btn-primary" [disabled]="!selectedAnswer() || submitting()" (click)="submit()">
                {{ submitting() ? 'Submitting…' : 'Submit' }}
              </button>
            } @else {
              <button class="btn-primary" (click)="next()">
                {{ isLast() ? 'See results' : 'Next' }}
              </button>
            }
          </div>
        }
      </div>
    }
  `,
  styles: [`
    .center { text-align: center; padding: 4rem; }
    .play { max-width: 600px; margin: 2rem auto; padding: 1rem; }
    .progress { color: #6b7280; margin-bottom: 1.5rem; }
    .question h2 { margin-bottom: 2rem; font-size: 1.5rem; }
    .choices { display: grid; grid-template-columns: 1fr 1fr; gap: 1rem; margin-bottom: 1.5rem; }
    .choice {
      padding: 1rem; border: 2px solid #d1d5db; border-radius: 8px;
      background: white; cursor: pointer; font-size: 1rem;
    }
    .choice:hover:not(:disabled) { border-color: #3b82f6; }
    .choice.selected { border-color: #3b82f6; background: #eff6ff; }
    .choice:disabled { cursor: not-allowed; opacity: 0.7; }
    .btn-primary {
      width: 100%; padding: 0.75rem; background: #3b82f6;
      color: white; border: none; border-radius: 8px; font-size: 1rem; cursor: pointer;
    }
    .btn-primary:hover:not(:disabled) { background: #2563eb; }
    .btn-primary:disabled { opacity: 0.5; cursor: not-allowed; }
  `]
})
export class QuizPlayComponent implements OnInit {
  private route = inject(ActivatedRoute);
  private router = inject(Router);
  private quizService = inject(QuizService);

  quiz = signal<Quiz | null>(null);
  loading = signal(true);
  submitting = signal(false);
  currentIndex = signal(0);
  selectedAnswer = signal('');

  currentQuestion = computed<QuizQuestion | null>(() => {
    const q = this.quiz();
    return q ? q.questions[this.currentIndex()] ?? null : null;
  });

  isLast = computed(() => {
    const q = this.quiz();
    return q ? this.currentIndex() === q.questions.length - 1 : false;
  });

  ngOnInit(): void {
    const quizId = this.route.snapshot.paramMap.get('quizId')!;
    this.quizService.getQuiz(quizId).subscribe({
      next: (quiz) => { this.quiz.set(quiz); this.loading.set(false); },
      error: () => this.router.navigate(['/'])
    });
  }

  select(choice: string): void {
    this.selectedAnswer.set(choice);
  }

  submit(): void {
    const q = this.currentQuestion();
    if (!q || !this.selectedAnswer()) return;
    this.submitting.set(true);
    this.quizService.answerQuestion(this.quiz()!.id, q.id, this.selectedAnswer()).subscribe({
      next: () => {
        this.quiz.update(quiz => {
          if (!quiz) return quiz;
          const updated = { ...quiz, questions: quiz.questions.map((question, i) =>
            i === this.currentIndex() ? { ...question, answered: true } : question
          )};
          return updated;
        });
        this.submitting.set(false);
      },
      error: () => this.submitting.set(false)
    });
  }

  next(): void {
    if (this.isLast()) {
      this.router.navigate(['/quiz/result', this.quiz()!.id]);
    } else {
      this.currentIndex.update(i => i + 1);
      this.selectedAnswer.set('');
    }
  }
}
