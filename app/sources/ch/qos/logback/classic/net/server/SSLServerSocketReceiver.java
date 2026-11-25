package ch.qos.logback.classic.net.server;

import ch.qos.logback.core.net.ssl.ConfigurableSSLServerSocketFactory;
import ch.qos.logback.core.net.ssl.SSLComponent;
import ch.qos.logback.core.net.ssl.SSLConfiguration;
import ch.qos.logback.core.net.ssl.SSLParametersConfiguration;
import javax.net.ServerSocketFactory;
import javax.net.ssl.SSLContext;

/* JADX INFO: loaded from: classes2.dex */
public class SSLServerSocketReceiver extends ServerSocketReceiver implements SSLComponent {
    private ServerSocketFactory socketFactory;
    private SSLConfiguration ssl;

    @Override // ch.qos.logback.classic.net.server.ServerSocketReceiver
    public ServerSocketFactory getServerSocketFactory() throws Exception {
        ServerSocketFactory serverSocketFactory = this.socketFactory;
        if (serverSocketFactory != null) {
            return serverSocketFactory;
        }
        SSLContext sSLContextCreateContext = getSsl().createContext(this);
        SSLParametersConfiguration parameters = getSsl().getParameters();
        parameters.setContext(getContext());
        ConfigurableSSLServerSocketFactory configurableSSLServerSocketFactory = new ConfigurableSSLServerSocketFactory(parameters, sSLContextCreateContext.getServerSocketFactory());
        this.socketFactory = configurableSSLServerSocketFactory;
        return configurableSSLServerSocketFactory;
    }

    @Override // ch.qos.logback.core.net.ssl.SSLComponent
    public SSLConfiguration getSsl() {
        SSLConfiguration sSLConfiguration = this.ssl;
        if (sSLConfiguration != null) {
            return sSLConfiguration;
        }
        SSLConfiguration sSLConfiguration2 = new SSLConfiguration();
        this.ssl = sSLConfiguration2;
        return sSLConfiguration2;
    }

    @Override // ch.qos.logback.core.net.ssl.SSLComponent
    public void setSsl(SSLConfiguration sSLConfiguration) {
        this.ssl = sSLConfiguration;
    }
}
