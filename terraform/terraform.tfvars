aws_region        = "us-east-1"

cluster_name      = "exercise22-cluster"
cluster_version   = "1.33"

vpc_name          = "exercise22-vpc"
vpc_cidr          = "10.0.0.0/16"

node_instance_type = "t3.micro"

desired_nodes = 3
min_nodes     = 3
max_nodes     = 6