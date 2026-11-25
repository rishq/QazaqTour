package ch.qos.logback.core.net.ssl;

/* JADX INFO: loaded from: classes2.dex */
public class SSLConfiguration extends SSLContextFactoryBean {
    private SSLParametersConfiguration parameters;

    public SSLParametersConfiguration getParameters() {
        SSLParametersConfiguration sSLParametersConfiguration = this.parameters;
        if (sSLParametersConfiguration != null) {
            return sSLParametersConfiguration;
        }
        SSLParametersConfiguration sSLParametersConfiguration2 = new SSLParametersConfiguration();
        this.parameters = sSLParametersConfiguration2;
        return sSLParametersConfiguration2;
    }

    public void setParameters(SSLParametersConfiguration sSLParametersConfiguration) {
        this.parameters = sSLParametersConfiguration;
    }
}
