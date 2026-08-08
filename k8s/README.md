# Kubernetes Manifests

These manifests deploy the Spring Boot application to a Kubernetes cluster.

## Files

| File | Description |
|------|-------------|
| `deployment.yaml` | Deployment (2 replicas) + ClusterIP Service |

## Prerequisites

- A running Kubernetes cluster (minikube, kind, k3s, EKS, GKE, AKS, etc.)
- `kubectl` configured
- The Docker image available in GHCR:
  ```
  ghcr.io/marshall-s-pillai/java-docker-gha-practice:latest
  ```

## Deploy

```bash
# Apply the manifests
kubectl apply -f k8s/deployment.yaml

# Check status
kubectl get pods -l app=java-docker-gha-practice
kubectl get svc java-docker-gha-practice

# Port-forward to test locally
kubectl port-forward svc/java-docker-gha-practice 8080:80

# Then open http://localhost:8080
```

## Notes

- Image is pulled from GitHub Container Registry.
- If the package is private, create an imagePullSecret and reference it in the Deployment.
- Health checks use the `/health` endpoint.
- Resource requests/limits are set conservatively for practice environments.
