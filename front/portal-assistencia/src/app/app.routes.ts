import { Routes } from '@angular/router';
import { LoginComponent } from './features/auth/login/login.component';
import { DashboardComponent } from './features/dashboard/dashboard.component';
import { CadastroClienteComponent } from './features/clientes/cadastro/cadastro-cliente.component';
import { CadastroProdutoComponent } from './features/produtos/cadastro/produto.component';
import { MainLayoutComponent } from './core/layout/main-layout.component';
import { AuthGuard } from './core/auth/auth.guard';

export const routes: Routes = [

  // 🔓 PÚBLICO
  {
    path: 'login',
    component: LoginComponent
  },

  // 🔐 PRIVADO (SHELL)
  {
    path: '',
    component: MainLayoutComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: 'dashboard', component: DashboardComponent
      },

      {
        path: '', redirectTo: 'dashboard', pathMatch: 'full'},
      
      { path: 'clientes', component: CadastroClienteComponent },

      { path: 'produtos', component: CadastroProdutoComponent },
    ]
  },

  {
    path: '**',
    redirectTo: ''
  }
];
