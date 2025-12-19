import { provideHttpClient, withInterceptors } from '@angular/common/http';
import { jwtInterceptor } from './auth/jwt.interceptor';

export const CORE_PROVIDERS = [
  provideHttpClient(withInterceptors([jwtInterceptor]))
];