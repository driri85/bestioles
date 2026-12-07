-- Comptes : mots de passe hachés (BCrypt, produits avec Hacher.java) et rôles
UPDATE person SET mdp = '{bcrypt}$2a$10$xrwMj.D0bh1BUQS5Wd/J7uHgjsDbmdW530CS1PqQXaoqvZK7so9/S'
    WHERE login = 'lmartin';
UPDATE person SET mdp = '{bcrypt}$2a$10$PaQfiAmvWxTMQjSaxnHXyeVDC.84A6aw1hnGEbjiMqlmAhk2OzdKC'
    WHERE login = 'hlamarque';
UPDATE person SET mdp = '{bcrypt}$2a$10$VM86ctllz.cptivFugcBxOE9JWToQghYIFwlT8pGF/ZmZPPXb8KQm'
    WHERE login = 'kbenali';
UPDATE person SET mdp = '{bcrypt}$2a$10$FCIQqnT9HzanxVxqjdXTiuXm99PZSmuzkJWYlH2xIhSsaaBZN.MhK'
    WHERE login = 'srossi';

UPDATE person SET active = 0 WHERE login = 'srossi';

INSERT INTO person_role (person_id, role_id)
SELECT p.id, r.id FROM person p, role r
WHERE r.label = 'ROLE_USER'
   OR (p.login = 'hlamarque' AND r.label = 'ROLE_ADMIN');
