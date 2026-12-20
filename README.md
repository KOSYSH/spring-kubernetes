# Lab 16 — Déploiement d’une application Spring Boot sur Kubernetes

## Vérifier et publier l’image

![Test local de l’image Spring Boot dans VS Code](captures/l16-01-image.png)

L’image 1.0 construite avec Podman démarre et répond sur `/hello`.

![Publication sur GitHub Container Registry](captures/l16-registry.png)

GitHub Actions publie les versions 1.0 et 2.0 sur GHCR. Les images construites localement à partir des mêmes sources sont chargées dans kind pour le déploiement.

## Déployer et tester l’API

![Déploiement initial et Service NodePort](captures/l16-03-deploy.png)

Les manifestes créent un Deployment avec deux Pods prêts et un Service de type NodePort.

![Journaux de l’application Spring Boot](captures/l16-04-logs.png)

Les journaux des deux Pods montrent l’initialisation de l’application.

![Réponse de l’API dans Chrome](captures/l16-05-api.png)

Le Service répond sur `/owners` avec la version 1.0. La redirection locale de port permet d’y accéder depuis Chrome.

## Mettre à l’échelle et mettre à jour

![Changement du nombre de répliques](captures/l16-06-scale.png)

Le Deployment passe de deux à cinq répliques, puis revient à deux.

![Mise à jour progressive vers la version 2.0](captures/l16-07-update.png)

Kubernetes remplace progressivement les Pods par ceux de la version 2.0.

## Diagnostiquer un échec et revenir à la version précédente

![Pod bloqué lors du téléchargement de l’image](captures/l16-08-failure.png)

L’image inexistante provoque une erreur de téléchargement. L’état du Pod et les événements Kubernetes permettent de repérer l’échec.

![Retour à la dernière version fonctionnelle](captures/l16-09-rollback.png)

Le rollback rétablit deux répliques prêtes avec l’image 2.0. L’historique affiche les révisions du Deployment.
