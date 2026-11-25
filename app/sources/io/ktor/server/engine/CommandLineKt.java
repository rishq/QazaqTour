package io.ktor.server.engine;

import defpackage.jz4;
import defpackage.k530;
import defpackage.lr;
import defpackage.nb4;
import defpackage.sdx;
import defpackage.sjk;
import io.ktor.server.application.ApplicationKt;
import io.ktor.server.application.ServerConfig;
import io.ktor.server.application.ServerConfigBuilder;
import io.ktor.server.config.ApplicationConfig;
import io.ktor.server.config.ApplicationConfigKt;
import io.ktor.server.config.ApplicationConfigValue;
import io.ktor.server.config.ConfigLoader;
import io.ktor.server.config.MapApplicationConfig;
import io.ktor.server.config.MergedApplicationConfigKt;
import io.ktor.util.PlatformUtils;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import java.io.IOException;
import java.security.KeyStoreException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.c;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a)\u0010\t\u001a\u00020\b2\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00070\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\u000e\u001a\u00020\r*\u00020\u000b2\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000f\u001a)\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007*\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"", "", "args", "Lio/ktor/server/engine/CommandLineConfig;", "CommandLineConfig", "([Ljava/lang/String;)Lio/ktor/server/engine/CommandLineConfig;", "", "Lkotlin/Pair;", "Lio/ktor/server/config/ApplicationConfig;", "buildApplicationConfig", "(Ljava/util/List;)Lio/ktor/server/config/ApplicationConfig;", "Lio/ktor/server/engine/ApplicationEngine$Configuration;", "deploymentConfig", "", "loadCommonConfiguration", "(Lio/ktor/server/engine/ApplicationEngine$Configuration;Lio/ktor/server/config/ApplicationConfig;)V", "", "ch", "splitPair", "(Ljava/lang/String;C)Lkotlin/Pair;", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CommandLineKt {
    public static final CommandLineConfig CommandLineConfig(String[] strArr) throws IOException, KeyStoreException {
        strArr.getClass();
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            Pair<String, String> pairSplitPair = splitPair(str, '=');
            if (pairSplitPair != null) {
                arrayList.add(pairSplitPair);
            }
        }
        Map mapL = sjk.l(arrayList);
        ApplicationConfig applicationConfigBuildApplicationConfig = buildApplicationConfig(arrayList);
        String strTryGetString = ApplicationConfigKt.tryGetString(applicationConfigBuildApplicationConfig, ConfigKeys.applicationIdPath);
        if (strTryGetString == null) {
            strTryGetString = "Application";
        }
        ServerConfig serverConfig = ApplicationKt.serverConfig(ApplicationEnvironmentBuilderKt.applicationEnvironment(new lr((Object) KtorSimpleLoggerJvmKt.KtorSimpleLogger(strTryGetString), (Object) strArr, (Object) applicationConfigBuildApplicationConfig, (byte) 18)), new nb4((Object) mapL, (Object) applicationConfigBuildApplicationConfig, (byte) 6));
        String strTryGetString2 = (String) mapL.get("-host");
        if (strTryGetString2 == null && (strTryGetString2 = ApplicationConfigKt.tryGetString(applicationConfigBuildApplicationConfig, ConfigKeys.hostConfigPath)) == null) {
            strTryGetString2 = "0.0.0.0";
        }
        String str2 = strTryGetString2;
        String strTryGetString3 = (String) mapL.get("-port");
        if (strTryGetString3 == null) {
            strTryGetString3 = ApplicationConfigKt.tryGetString(applicationConfigBuildApplicationConfig, ConfigKeys.hostPortPath);
        }
        String strTryGetString4 = (String) mapL.get("-sslPort");
        if (strTryGetString4 == null) {
            strTryGetString4 = ApplicationConfigKt.tryGetString(applicationConfigBuildApplicationConfig, ConfigKeys.hostSslPortPath);
        }
        String str3 = strTryGetString4;
        String strTryGetString5 = (String) mapL.get("-sslKeyStore");
        if (strTryGetString5 == null) {
            strTryGetString5 = ApplicationConfigKt.tryGetString(applicationConfigBuildApplicationConfig, ConfigKeys.hostSslKeyStore);
        }
        String str4 = strTryGetString5;
        String strTryGetString6 = ApplicationConfigKt.tryGetString(applicationConfigBuildApplicationConfig, ConfigKeys.hostSslKeyStorePassword);
        String string = strTryGetString6 != null ? StringsKt.r0(strTryGetString6).toString() : null;
        String strTryGetString7 = ApplicationConfigKt.tryGetString(applicationConfigBuildApplicationConfig, ConfigKeys.hostSslPrivateKeyPassword);
        String string2 = strTryGetString7 != null ? StringsKt.r0(strTryGetString7).toString() : null;
        String strTryGetString8 = ApplicationConfigKt.tryGetString(applicationConfigBuildApplicationConfig, ConfigKeys.hostSslKeyAlias);
        if (strTryGetString8 == null) {
            strTryGetString8 = "mykey";
        }
        String str5 = strTryGetString8;
        if (strTryGetString3 == null && str3 == null) {
            k530.l("Neither port nor sslPort specified. Use command line options -port/-sslPort or configure connectors in application.conf");
            return null;
        }
        BaseApplicationEngine.Configuration configuration = new BaseApplicationEngine.Configuration();
        if (strTryGetString3 != null) {
            List<EngineConnectorConfig> connectors = configuration.getConnectors();
            EngineConnectorBuilder engineConnectorBuilder = new EngineConnectorBuilder(null, 1, null);
            engineConnectorBuilder.setHost(str2);
            engineConnectorBuilder.setPort(Integer.parseInt(strTryGetString3));
            connectors.add(engineConnectorBuilder);
        }
        if (str3 != null) {
            EnvironmentUtilsJvmKt.configureSSLConnectors(configuration, str2, str3, str4, string, string2, str5);
        }
        return new CommandLineConfig(serverConfig, configuration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CommandLineConfig$lambda$1(Logger logger, String[] strArr, ApplicationConfig applicationConfig, ApplicationEnvironmentBuilder applicationEnvironmentBuilder) {
        applicationEnvironmentBuilder.getClass();
        applicationEnvironmentBuilder.setLog(logger);
        EnvironmentUtilsJvmKt.configurePlatformProperties(applicationEnvironmentBuilder, strArr);
        applicationEnvironmentBuilder.setConfig(applicationConfig);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CommandLineConfig$lambda$4(Map map, ApplicationConfig applicationConfig, ServerConfigBuilder serverConfigBuilder) {
        List<String> listTryGetStringList;
        serverConfigBuilder.getClass();
        String strTryGetString = (String) map.get("-path");
        if (strTryGetString == null && (strTryGetString = ApplicationConfigKt.tryGetString(applicationConfig, ConfigKeys.rootPathPath)) == null) {
            strTryGetString = "";
        }
        serverConfigBuilder.setRootPath(strTryGetString);
        String strTryGetString2 = ApplicationConfigKt.tryGetString(applicationConfig, ConfigKeys.developmentModeKey);
        serverConfigBuilder.setDevelopmentMode(strTryGetString2 != null ? Boolean.parseBoolean(strTryGetString2) : PlatformUtils.INSTANCE.getIS_DEVELOPMENT_MODE());
        String str = (String) map.get("-watch");
        if (str == null || (listTryGetStringList = StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, null)) == null) {
            listTryGetStringList = ApplicationConfigKt.tryGetStringList(applicationConfig, ConfigKeys.hostWatchPaths);
        }
        if (listTryGetStringList != null) {
            serverConfigBuilder.setWatchPaths(listTryGetStringList);
        }
        return Unit.a;
    }

    public static final ApplicationConfig buildApplicationConfig(List<Pair<String, String>> list) {
        ApplicationConfig applicationConfigLoad$default;
        list.getClass();
        List<Pair<String, String>> list2 = list;
        ArrayList<Pair> arrayList = new ArrayList();
        for (Object obj : list2) {
            if (c.t((String) ((Pair) obj).b, "-P:", false)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        for (Pair pair : arrayList) {
            arrayList2.add(new Pair(StringsKt.Y("-P:", (String) pair.b), pair.c));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list2) {
            if (Intrinsics.f(((Pair) obj2).b, "-config")) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList4.add((String) ((Pair) it.next()).c);
        }
        MapApplicationConfig mapApplicationConfig = new MapApplicationConfig(arrayList2);
        MapApplicationConfig mapApplicationConfig2 = new MapApplicationConfig(EnvironmentUtilsJvmKt.getKtorEnvironmentProperties());
        int size = arrayList4.size();
        if (size == 0) {
            applicationConfigLoad$default = ConfigLoader.Companion.load$default(ConfigLoader.INSTANCE, null, 1, null);
        } else if (size != 1) {
            ArrayList arrayList5 = new ArrayList(jz4.q(10, arrayList4));
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                arrayList5.add(ConfigLoader.INSTANCE.load((String) it2.next()));
            }
            Iterator it3 = arrayList5.iterator();
            if (!it3.hasNext()) {
                k530.o("Empty collection can't be reduced.");
                return null;
            }
            Object next = it3.next();
            while (it3.hasNext()) {
                next = MergedApplicationConfigKt.mergeWith((ApplicationConfig) next, (ApplicationConfig) it3.next());
            }
            applicationConfigLoad$default = (ApplicationConfig) next;
        } else {
            applicationConfigLoad$default = ConfigLoader.INSTANCE.load((String) CollectionsKt.x0(arrayList4));
        }
        return MergedApplicationConfigKt.mergeWith(MergedApplicationConfigKt.mergeWith(applicationConfigLoad$default, mapApplicationConfig2), mapApplicationConfig);
    }

    public static final void loadCommonConfiguration(ApplicationEngine.Configuration configuration, ApplicationConfig applicationConfig) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        configuration.getClass();
        applicationConfig.getClass();
        ApplicationConfigValue applicationConfigValuePropertyOrNull = applicationConfig.propertyOrNull("callGroupSize");
        if (applicationConfigValuePropertyOrNull != null && (string5 = applicationConfigValuePropertyOrNull.getString()) != null) {
            configuration.setCallGroupSize(Integer.parseInt(string5));
        }
        ApplicationConfigValue applicationConfigValuePropertyOrNull2 = applicationConfig.propertyOrNull("connectionGroupSize");
        if (applicationConfigValuePropertyOrNull2 != null && (string4 = applicationConfigValuePropertyOrNull2.getString()) != null) {
            configuration.setConnectionGroupSize(Integer.parseInt(string4));
        }
        ApplicationConfigValue applicationConfigValuePropertyOrNull3 = applicationConfig.propertyOrNull("workerGroupSize");
        if (applicationConfigValuePropertyOrNull3 != null && (string3 = applicationConfigValuePropertyOrNull3.getString()) != null) {
            configuration.setWorkerGroupSize(Integer.parseInt(string3));
        }
        ApplicationConfigValue applicationConfigValuePropertyOrNull4 = applicationConfig.propertyOrNull("shutdownGracePeriod");
        if (applicationConfigValuePropertyOrNull4 != null && (string2 = applicationConfigValuePropertyOrNull4.getString()) != null) {
            configuration.setShutdownGracePeriod(Long.parseLong(string2));
        }
        ApplicationConfigValue applicationConfigValuePropertyOrNull5 = applicationConfig.propertyOrNull("shutdownTimeout");
        if (applicationConfigValuePropertyOrNull5 == null || (string = applicationConfigValuePropertyOrNull5.getString()) == null) {
            return;
        }
        configuration.setShutdownTimeout(Long.parseLong(string));
    }

    public static final Pair<String, String> splitPair(String str, char c) {
        str.getClass();
        int iQ = StringsKt.Q(str, c, 0, 6);
        if (iQ == -1) {
            return null;
        }
        return new Pair<>(sdx.J(iQ, str), sdx.E(iQ + 1, str));
    }
}
