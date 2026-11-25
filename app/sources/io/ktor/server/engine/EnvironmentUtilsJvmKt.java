package io.ktor.server.engine;

import ch.qos.logback.core.joran.action.Action;
import defpackage.k530;
import defpackage.sjk;
import defpackage.u;
import defpackage.usa;
import defpackage.vbh;
import defpackage.vei;
import defpackage.wg3;
import io.ktor.server.application.ApplicationEnvironment;
import io.ktor.util.CharsetKt;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.net.URLClassLoader;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\u001aI\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\u000e\u001a\u00020\b*\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a!\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00110\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0014\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001f\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lio/ktor/server/engine/ApplicationEngine$Configuration;", "", "host", "sslPort", "sslKeyStorePath", "sslKeyStorePassword", "sslPrivateKeyPassword", "sslKeyAlias", "", "configureSSLConnectors", "(Lio/ktor/server/engine/ApplicationEngine$Configuration;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lio/ktor/server/engine/ApplicationEnvironmentBuilder;", "", "args", "configurePlatformProperties", "(Lio/ktor/server/engine/ApplicationEnvironmentBuilder;[Ljava/lang/String;)V", "", "Lkotlin/Pair;", "getKtorEnvironmentProperties", "()Ljava/util/List;", Action.KEY_ATTRIBUTE, "getEnvironmentProperty", "(Ljava/lang/String;)Ljava/lang/String;", "value", "setEnvironmentProperty", "(Ljava/lang/String;Ljava/lang/String;)V", "clearEnvironmentProperty", "(Ljava/lang/String;)V", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class EnvironmentUtilsJvmKt {
    public static final void clearEnvironmentProperty(String str) {
        str.getClass();
        System.clearProperty(str);
    }

    public static final void configurePlatformProperties(ApplicationEnvironmentBuilder applicationEnvironmentBuilder, String[] strArr) {
        ClassLoader classLoader;
        applicationEnvironmentBuilder.getClass();
        strArr.getClass();
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            Pair<String, String> pairSplitPair = CommandLineKt.splitPair(str, '=');
            if (pairSplitPair != null) {
                arrayList.add(pairSplitPair);
            }
        }
        String str2 = (String) sjk.l(arrayList).get("-jar");
        URL url = str2 != null ? (c.t(str2, "file:", false) || c.t(str2, "jrt:", false) || c.t(str2, "jar:", false)) ? new URI(str2).toURL() : new File(str2).toURI().toURL() : null;
        if (url != null) {
            classLoader = new URLClassLoader(new URL[]{url}, ApplicationEnvironment.class.getClassLoader());
        } else {
            classLoader = ApplicationEnvironment.class.getClassLoader();
            classLoader.getClass();
        }
        applicationEnvironmentBuilder.setClassLoader(classLoader);
    }

    public static final void configureSSLConnectors(ApplicationEngine.Configuration configuration, String str, String str2, String str3, String str4, String str5, String str6) throws IOException, KeyStoreException {
        configuration.getClass();
        str.getClass();
        str2.getClass();
        str6.getClass();
        if (str3 == null) {
            k530.l("SSL requires keystore: use -sslKeyStore=path or ktor.security.ssl.keyStore config");
            return;
        }
        if (str4 == null) {
            k530.l("SSL requires keystore password: use ktor.security.ssl.keyStorePassword config");
            return;
        }
        if (str5 == null) {
            k530.l("SSL requires certificate password: use ktor.security.ssl.privateKeyPassword config");
            return;
        }
        File file = new File(str3);
        if (!file.exists() && !file.isAbsolute()) {
            file = new File(".", str3).getAbsoluteFile();
        }
        KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            keyStore.load(fileInputStream, CharsetKt.toCharArray(str4));
            Unit unit = Unit.a;
            fileInputStream.close();
            if (keyStore.getKey(str6, CharsetKt.toCharArray(str5)) == null) {
                wg3.l(u.j("The specified key ", str6, " doesn't exist in the key store ", str3));
                return;
            }
            usa usaVar = new usa(str4, (byte) 0);
            usa usaVar2 = new usa(str5, (byte) 1);
            List<EngineConnectorConfig> connectors = configuration.getConnectors();
            EngineSSLConnectorBuilder engineSSLConnectorBuilder = new EngineSSLConnectorBuilder(keyStore, str6, usaVar, usaVar2);
            engineSSLConnectorBuilder.setHost(str);
            engineSSLConnectorBuilder.setPort(Integer.parseInt(str2));
            engineSSLConnectorBuilder.setKeyStorePath(file);
            connectors.add(engineSSLConnectorBuilder);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vbh.o(fileInputStream, th);
                throw th2;
            }
        }
    }

    public static final String getEnvironmentProperty(String str) {
        str.getClass();
        return System.getProperty(str);
    }

    public static final List<Pair<String, String>> getKtorEnvironmentProperties() {
        vei veiVarB = kotlin.collections.a.b();
        Properties properties = System.getProperties();
        properties.getClass();
        for (Map.Entry entry : properties.entrySet()) {
            Object key = entry.getKey();
            String str = key instanceof String ? (String) key : null;
            if (str != null && c.t(str, "ktor.", false)) {
                Object value = entry.getValue();
                String str2 = value instanceof String ? (String) value : null;
                if (str2 != null) {
                    veiVarB.add(new Pair(str, str2));
                }
            }
        }
        return kotlin.collections.a.a(veiVarB);
    }

    public static final void setEnvironmentProperty(String str, String str2) {
        str.getClass();
        str2.getClass();
        System.setProperty(str, str2);
    }
}
