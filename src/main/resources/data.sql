-- Wstawianie kelnerów
INSERT INTO waiter (id, name) VALUES
                                  ('11111111-1111-1111-1111-111111111111', 'Jan Kowalski'),
                                  ('22222222-2222-2222-2222-222222222222', 'Anna Nowak');

-- Wstawianie stolików przypisanych do kelnerów
INSERT INTO table_entity (id, table_number, waiter_id) VALUES
                                                    ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa', 'T1', '11111111-1111-1111-1111-111111111111'),
                                                    ('bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb', 'T2', '11111111-1111-1111-1111-111111111111'),
                                                    ('cccccccc-cccc-cccc-cccc-cccccccccccc', 'T3', '22222222-2222-2222-2222-222222222222');
