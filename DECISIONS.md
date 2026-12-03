T1 : 
Plusieurs solutions ont été indentifiées :
- 3 bom indiquants les versions de chaque stack et 1 pom parent pour factoriser les plugins
- extraire le bom dans un repo git séparé avec 3 versions différentes, une pour chaque bom
- un seul bom définissant plusieurs profiles maven, un pour chaque stack

La première solution implique une duplication des plugins, la 3eme implique une gestion de 3 branches différents sur le meme dépot git et la 4eme rajoute une complexité sur la gestion des profiles.

**C'est donc la 1ère qui est retenue.**


T2 : Afin de laisser un minimum d'importance à la discipline des developpeurs, la solution identifiée est de créer un nouveau bom unquiement pour les librairies commons pour ne pas impacter les bom pouvant etre utilisés par les services.
On y ajoute le maven-compiler-plugin ainsi que la propriété maven.compiler.release à 8 pour que le bytcode produit soit compatible java 8, ainsi que le maven-enforcer-plugin pour forcer des dépendances compatibles java 8.


T3: La propriété boxtal.soc.enabled est erronée, celle attendue est boxtal.socle.enable, il est donc necessaire de mettre a jour cette propriété dans la documentation (readme.md) et dans les services.
De plus, la configuration de spring auto-configuration n'est pas compatible avec springboot 3, il est necessaire d'ajouter le fichier org.springframework.boot.autoconfigure.AutoConfiguration.imports, on peut alors supprimer la configuration présente dans princing-service.


T4: Afin de dépendre uniquement du socle, on commence par définir l'objectMapper depuis le socle pour eviter qu'il soit modifié par la configuration des différents services. Un test unitaire est ajouté pour que le build ne passe pas si une evolution cassante et apportée et ainsi assurer la compatibilité avec la version précédente.


T5: 
- Correction de l'URL des healthCheck dans les dockerfiles
- Correction du depends_on dans le docker-compose
- Correction de la variable d'environnement CATALOG_URL dont le nom ne correspond pas a sa definition dans pricing-service, et de l'url pour utiliser le network du docker-compose
- allocation de resources "par defaut" pour les conteneurs

T6: Pour continuer dans la logique précédente et rester dans un système uniforme tout en gardant la compatibilité spring-boot2 et springboot-3 malgré leurs incompatibilités, il a été décidé de faire deux nouveaux modules dédiés à spring security, l'un en spring-boot2, l'autre en spring-boot3.

L'utilisateur de demo présent dans boxtal-realm.json ayant un role de lecture de pricing, il a été décidé d'ajouter un filtre sur le controlleur pour verifier la présence de cet role lors d'un appel à pricing.

Un fichier PricingRequests.http a été rajouté afin de tester facilement les appels REST.