export interface QuizQuestion {
  id: string;
  targetCountryCode: string;
  targetCountryName: string;
  type: string;
  choices: string[];
  answered: boolean;
  correct: boolean | null;
}

export interface Quiz {
  id: string;
  questions: QuizQuestion[];
  complete: boolean;
}

export interface QuizStarted {
  quizId: string;
  sessionId: string;
}

export interface Score {
  correct: number;
  total: number;
  percentage: number;
  perfect: boolean;
}

export interface StartQuizRequest {
  type: string;
  difficulty: string;
  questionCount: number;
}

export interface AnswerResult {
  correct: boolean;
}
