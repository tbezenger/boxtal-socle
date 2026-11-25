T1 : 
Plusieurs solutions ont été indentifiées :
- 3 bom indiquants les versions de chaque stack et 1 pom parent pour factoriser les plugins
- extraire le bom dans un repo git séparé avec 3 versions différentes, une pour chaque bom
- un seul bom définissant plusieurs profiles maven, un pour chaque stack

La première solution implique une duplication des plugins, la 3eme implique une gestion de 3 branches différents sur le meme dépot git et la 4eme rajoute une complexité sur la gestion des profiles.

**C'est donc la 1ère qui est retenue.**


T2 : 
