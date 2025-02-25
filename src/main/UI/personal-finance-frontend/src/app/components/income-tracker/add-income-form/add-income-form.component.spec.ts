import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AddIncomeFormComponent } from './add-income-form.component';

describe('AddIncomeFormComponent', () => {
  let component: AddIncomeFormComponent;
  let fixture: ComponentFixture<AddIncomeFormComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AddIncomeFormComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(AddIncomeFormComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
