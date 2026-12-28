package DesignPattern.builderDesignPattern.simpleBuilderPattern.enums.builder;

import DesignPattern.builderDesignPattern.simpleBuilderPattern.enums.Method;

public class HttpRequest {
    private final String url;
    private final Method method;
    private final String body;
    private final String authToken;
    private final Long connectionTimeout;
    private final Long readTimeout;
    private final boolean followRedirect;

    private HttpRequest(Builder builder) {
        this.url = builder.url;
        this.method = builder.method;
        this.body = builder.body;
        this.authToken = builder.authToken;
        this.connectionTimeout = builder.connectionTimeout;
        this.readTimeout = builder.readTimeout;
        this.followRedirect = builder.followRedirect;
    }

    public String getUrl() {
        return url;
    }

    public Method getMethod() {
        return method;
    }

    public String getBody() {
        return body;
    }

    public String getAuthToken() {
        return authToken;
    }

    public Long getConnectionTimeout() {
        return connectionTimeout;
    }

    public Long getReadTimeout() {
        return readTimeout;
    }

    public boolean isFollowRedirect() {
        return followRedirect;
    }

    public static class Builder {
        // Necessary
        private final String url;

        public Builder(String url) {
            this.url = url;
        }

        // optional
        private  Method method = Method.GET;
        private  String body;
        private String authToken;
        private  Long connectionTimeout = 5000L;
        private  Long readTimeout = 1000L;
        private  boolean followRedirect = true;

        public Builder method(Method method) {
            this.method = method;
            return this;
        }

        public Builder body(String body) {
            this.body = body;
            return this;
        }

        public Builder connectionTimeout(Long connectionTimeout) {
            this.connectionTimeout = connectionTimeout;
            return this;
        }

        public Builder readTimeout(Long readTimeout) {
            this.readTimeout = readTimeout;
            return this;
        }


        public Builder followRedirect(boolean followRedirect) {
            this.followRedirect = followRedirect;
            return this;
        }

        public Builder authToken(String authToken) {
            this.authToken = authToken;
            return this;
        }

        public HttpRequest build() {
            if(url == null || url.trim().isBlank()) {
                throw new IllegalArgumentException("Enter a valid url");
            }
            if(method == null) {
                throw new IllegalArgumentException("Method is not been provided");
            }
            if(connectionTimeout <= 0 || readTimeout <= 0) {
                throw new IllegalArgumentException("Timeout must be positive");
            }

            return new HttpRequest(this);
        }
    }

}
