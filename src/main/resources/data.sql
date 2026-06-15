
INSERT INTO employeemodel (id, name, domain, salary, experience, dob, joined) VALUES
                                                                                  (1, 'Alice Smith', 'Engineering', 50000, 5, '1995-04-12 00:00:00', '2021-03-15 09:30:00'),
                                                                                  (2, 'Bob Jones', 'Marketing', 38000, 3, '1998-08-23 00:00:00', '2023-06-01 14:15:00'),
                                                                                  (3, 'Charlie Brown', 'Finance', 80000, 8, '1990-11-05 00:00:00', '2019-11-12 08:00:00'),
                                                                                  (4, 'Diana Prince', 'Human Resources', 40000, 4, '1993-02-14 00:00:00', '2022-01-20 11:45:00'),
                                                                                  (5, 'Evan Wright', 'Data Science', 60000, 6, '1991-07-29 00:00:00', '2020-08-05 16:20:00')
ON CONFLICT (id) DO NOTHING;
