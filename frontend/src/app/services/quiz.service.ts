import { inject, Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { AnswerResult, Quiz, QuizStarted, Score, StartQuizRequest } from '../models/quiz.model';

@Injectable({ providedIn: 'root' })
export class QuizService {
  private http = inject(HttpClient);
  private base = '/api/quizzes';

  startQuiz(request: StartQuizRequest): Observable<QuizStarted> {
    return this.http.post<QuizStarted>(this.base, request);
  }

  getQuiz(quizId: string): Observable<Quiz> {
    return this.http.get<Quiz>(`${this.base}/${quizId}`);
  }

  answerQuestion(quizId: string, questionId: string, answer: string): Observable<AnswerResult> {
    return this.http.post<AnswerResult>(
      `${this.base}/${quizId}/questions/${questionId}/answer`,
      { answer }
    );
  }

  getResult(quizId: string): Observable<Score> {
    return this.http.get<Score>(`${this.base}/${quizId}/result`);
  }
}
