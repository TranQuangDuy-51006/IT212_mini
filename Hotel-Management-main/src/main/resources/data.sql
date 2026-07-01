-- Sample data for testing
INSERT INTO rooms (room_number, room_type, price_per_night, status, capacity) VALUES
('101', 'SINGLE', 100.0, 'AVAILABLE', 1),
('102', 'DOUBLE', 150.0, 'AVAILABLE', 2),
('103', 'SUITE', 250.0, 'OCCUPIED', 4),
('104', 'DOUBLE', 150.0, 'CLEANING', 2),
('105', 'SINGLE', 100.0, 'AVAILABLE', 1);

INSERT INTO bookings (customer_id, room_id, check_in_date, check_out_date, status) VALUES
(1, 101, '2024-07-05', '2024-07-07', 'PENDING'),
(2, 102, '2024-07-06', '2024-07-08', 'CONFIRMED');

INSERT INTO housekeeping_tasks (room_id, task_type, status, assigned_to) VALUES
(103, 'CHECKOUT_CLEANING', 'PENDING', 'Maid-01'),
(104, 'DEEP_CLEANING', 'IN_PROGRESS', 'Maid-02');

INSERT INTO invoices (booking_id, room_id, room_price, number_of_nights, service_fee, status) VALUES
(1, 101, 100.0, 2, 10.0, 'DRAFTED'),
(2, 102, 150.0, 2, 15.0, 'ISSUED');
