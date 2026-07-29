terraform {
  required_providers {
    docker = {
      source  = "kreuzwerker/docker"
      version = "~> 3.0"
    }
  }
}

provider "docker" {}

resource "docker_image" "fib" {
  name = "fib:latest"
}

resource "docker_container" "fib-container" {
  name  = "fib-container"
  image = docker_image.fib.image_id


}