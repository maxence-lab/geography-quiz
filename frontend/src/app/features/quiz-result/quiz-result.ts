import { Component, inject, OnInit, signal } from '@angular/core';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { DecimalPipe } from '@angular/common';
import { QuizService } from '../../services/quiz.service';
import { Score } from '../../models/quiz.model';

@Component({
  selector: 'app-quiz-result',
  standalone: true,
  imports: [RouterLink, DecimalPipe],
  template: `
    @if (score()) {
      <div class="result">
        <h2>Quiz complete!</h2>

        @if (score()!.perfect) {
          <div class="badge">Perfect score! 🎉</div>
        }

        <div class="score-circle">
          <span class="pct">{{ score()!.percentage | number:'1.0-0' }}%</span>
        </div>

        <p>{{ score()!.correct }} / {{ score()!.total }} correct</p>

        <a routerLink="/quiz/setup" class="btn-primary">Play again</a>
      </div>
    }
  `,
  styles: [`
    .result { text-align: center; max-width: 400px; margin: 3rem auto; padding: 2rem; }
    h2 { font-size: 2rem; margin-bottom: 1rem; }
    .badge { background: #fef9c3; color: #854d0e; padding: 0.5rem 1rem; border-radius: 20px; display: inline-block; margin-bottom: 2rem; }
    .score-circle {
      width: 140px; height: 140px; border-radius: 50%;
      background: #eff6ff; border: 6px solid #3b82f6;
      display: flex; align-items: center; justify-content: center;
      margin: 0 auto 1.5rem;
    }
    .pct { font-size: 2rem; font-weight: 700; color: #1d4ed8; }
    p { font-size: 1.2rem; color: #4b5563; margin-bottom: 2rem; }
    .btn-primary {
      display: inline-block; padding: 0.75rem 2rem;
      background: #3b82f6; color: white; border-radius: 8px;
      text-decoration: none; font-size: 1rem;
    }
    .btn-primary:hover { background: #2563eb; }
  `]
})
export class QuizResultComponent implements OnInit {
  private route = inject(ActivatedRoute);
  private quizService = inject(QuizService);

  score = signal<Score | null>(null);

  ngOnInit(): void {
    const quizId = this.route.snapshot.paramMap.get('quizId')!;
    this.quizService.getResult(quizId).subscribe(score => this.score.set(score));
  }
}
