FROM wiremock/wiremock:latest
COPY wiremock/mappings /home/wiremock/mappings
ENTRYPOINT ["/docker-entrypoint.sh", "--global-response-templating", "--disable-gzip", "--verbose"]
