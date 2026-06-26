provider "aws" {
  region = var.aws_region

  default_tags {
    tags = {
      Project     = "Exercise22-HPA-ClusterAutoscaler"
      Environment = "Lab"
      ManagedBy   = "Terraform"
    }
  }
}