-- Insert Sample Members
INSERT INTO members (name, email, phone, member_type, join_date) VALUES
('Kasun Silva', 'kasun@fitcore.com', '0712345601', 'PREMIUM', '2023-01-15'),
('Amaya Jayasinghe', 'amaya@fitcore.com', '0712345602', 'PREMIUM', '2023-02-20'),
('Dilani Perera', 'dilani@fitcore.com', '0712345603', 'PREMIUM', '2023-03-10'),
('Nimal Perera', 'nimal@fitcore.com', '0712345604', 'NEW', '2024-11-01'),
('Ruwan Fernando', 'ruwan@fitcore.com', '0712345605', 'NEW', '2024-11-05');

-- Insert Sample Trainers
INSERT INTO trainers (name, email, specialization) VALUES
('Chamara De Silva', 'chamara@fitcore.com', 'Strength Training'),
('Sachini Weerasinghe', 'sachini@fitcore.com', 'Yoga & Flexibility');

-- Insert Sample Discounts
INSERT INTO discounts (member_type, default_discount, is_active) VALUES
('PREMIUM', 10, true),
('NEW', 0, true);

-- Insert Sample Payments
INSERT INTO payments (invoice_id, member_id, trainer_id, payee_type, amount, payment_method, discount_percent, final_amount, status, payment_date, notes) VALUES
('INV-001', 1, NULL, 'MEMBER', 5000, 'CARD', 10, 4500, 'PAID', '2024-11-15', 'Monthly membership - Premium'),
('INV-002', 4, NULL, 'MEMBER', 3000, 'CASH', 0, 3000, 'PAID', '2024-11-16', 'Monthly membership - New'),
('INV-003', 2, NULL, 'MEMBER', 5000, 'CARD', 10, 4500, 'PAID', '2024-11-17', 'Monthly membership - Premium'),
('INV-004', 5, NULL, 'MEMBER', 3000, 'CASH', 0, 3000, 'PENDING', '2024-11-18', 'Monthly membership - New');

-- Insert Sample Invoices
INSERT INTO invoices (invoice_number, payment_id, generated_date, total_amount, member_name, member_type) VALUES
('INV-001', 1, '2024-11-15', 4500, 'Kasun Silva', 'PREMIUM'),
('INV-002', 2, '2024-11-16', 3000, 'Nimal Perera', 'NEW'),
('INV-003', 3, '2024-11-17', 4500, 'Amaya Jayasinghe', 'PREMIUM'),
('INV-004', 4, '2024-11-18', 3000, 'Ruwan Fernando', 'NEW');
