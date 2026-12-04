-- Date du dernier vaccin de chaque animal ; NULL = inconnue (cas de tous les animaux actuels)
ALTER TABLE animal ADD COLUMN vaccine DATE NULL;
