import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [RouterLink],
  template: `
    <div class="home">
      <h1>Geography Quiz</h1>
      <p>Test your knowledge of world capitals!</p>
      <a routerLink="/quiz/setup" class="btn-primary">Play</a>
    </div>
  `,
  styles: [`
    .home { text-align: center; padding: 4rem 2rem; }
    h1 { font-size: 2.5rem; margin-bottom: 1rem; }
    p { font-size: 1.2rem; color: #666; margin-bottom: 2rem; }
    .btn-primary {
      display: inline-block; padding: 1rem 2rem;
      background: #3b82f6; color: white; border-radius: 8px;
      text-decoration: none; font-size: 1.1rem;
    }
    .btn-primary:hover { background: #2563eb; }
  `]
})
export class HomeComponent {}
