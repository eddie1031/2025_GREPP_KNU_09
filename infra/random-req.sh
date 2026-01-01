#!/bin/bash

for service in service-a service-b service-c; do
    for logic in logic1 logic2 logic3; do
        for i in {1..20}; do
            ng=$([ $((RANDOM % 2)) -eq 0 ] && echo "true" || echo "false")
            curl -s "http://localhost:8000/${service}/${logic}?success=${ng}"
            echo " -> ${service}/${logic}?success=${ng}"
        done
    done
done