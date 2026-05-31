INSERT INTO site_phase
(phase_name,password,phase_order,is_active,created_at,updated_at)
VALUES
('Closed','password',0,true,NOW(),NOW()),
('Pretest','password',1,false,NOW(),NOW()),
('Camp','password',2,false,NOW(),NOW()),
('Posttest','password',3,false,NOW(),NOW()),
('Certificate','password',4,false,NOW(),NOW()),
('Archived','password',5,false,NOW(),NOW())