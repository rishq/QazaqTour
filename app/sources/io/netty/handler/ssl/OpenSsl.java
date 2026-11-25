package io.netty.handler.ssl;

import ch.qos.logback.core.CoreConstants;
import io.ktor.sse.ServerSentEventKt;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.UnpooledByteBufAllocator;
import io.netty.internal.tcnative.Buffer;
import io.netty.internal.tcnative.CertificateCallback;
import io.netty.internal.tcnative.Library;
import io.netty.internal.tcnative.SSL;
import io.netty.internal.tcnative.SSLContext;
import io.netty.util.CharsetUtil;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.ReferenceCounted;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.NativeLibraryLoader;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.security.cert.CertificateException;
import javax.security.cert.X509Certificate;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class OpenSsl {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final Set<String> AVAILABLE_CIPHER_SUITES;
    private static final Set<String> AVAILABLE_JAVA_CIPHER_SUITES;
    private static final Set<String> AVAILABLE_OPENSSL_CIPHER_SUITES;
    private static final Set<String> CLIENT_DEFAULT_PROTOCOLS;
    static final List<String> DEFAULT_CIPHERS;
    private static final String[] DEFAULT_NAMED_GROUPS;
    static final String[] EXTRA_SUPPORTED_TLS_1_3_CIPHERS;
    static final String EXTRA_SUPPORTED_TLS_1_3_CIPHERS_STRING;
    private static final boolean IS_BORINGSSL;
    static final boolean JAVAX_CERTIFICATE_CREATION_SUPPORTED;
    static final String[] NAMED_GROUPS;
    private static final Set<String> SERVER_DEFAULT_PROTOCOLS;
    static final Set<String> SUPPORTED_PROTOCOLS_SET;
    private static final boolean SUPPORTS_KEYMANAGER_FACTORY;
    private static final boolean SUPPORTS_OCSP;
    private static final boolean TLSV13_SUPPORTED;
    private static final Throwable UNAVAILABILITY_CAUSE;
    private static final boolean USE_KEYMANAGER_FACTORY;
    private static final InternalLogger logger;

    /* JADX WARN: Code duplicated, block: B:104:0x023c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:147:0x02cb A[Catch: all -> 0x02cf, TryCatch #29 {all -> 0x02cf, blocks: (B:198:0x03b7, B:200:0x03be, B:203:0x03c5, B:206:0x03cc, B:209:0x03d3, B:210:0x03d6, B:145:0x02c4, B:147:0x02cb, B:152:0x02d6, B:155:0x02dd, B:158:0x02e4, B:159:0x02e7, B:161:0x02f0, B:163:0x030c, B:165:0x031e, B:167:0x0328, B:166:0x0325, B:168:0x032d, B:170:0x0333, B:175:0x0356, B:177:0x0364, B:179:0x0383, B:178:0x0370, B:180:0x038b), top: B:293:0x019e }] */
    /* JADX WARN: Code duplicated, block: B:152:0x02d6 A[Catch: all -> 0x02cf, TryCatch #29 {all -> 0x02cf, blocks: (B:198:0x03b7, B:200:0x03be, B:203:0x03c5, B:206:0x03cc, B:209:0x03d3, B:210:0x03d6, B:145:0x02c4, B:147:0x02cb, B:152:0x02d6, B:155:0x02dd, B:158:0x02e4, B:159:0x02e7, B:161:0x02f0, B:163:0x030c, B:165:0x031e, B:167:0x0328, B:166:0x0325, B:168:0x032d, B:170:0x0333, B:175:0x0356, B:177:0x0364, B:179:0x0383, B:178:0x0370, B:180:0x038b), top: B:293:0x019e }] */
    /* JADX WARN: Code duplicated, block: B:155:0x02dd A[Catch: all -> 0x02cf, TryCatch #29 {all -> 0x02cf, blocks: (B:198:0x03b7, B:200:0x03be, B:203:0x03c5, B:206:0x03cc, B:209:0x03d3, B:210:0x03d6, B:145:0x02c4, B:147:0x02cb, B:152:0x02d6, B:155:0x02dd, B:158:0x02e4, B:159:0x02e7, B:161:0x02f0, B:163:0x030c, B:165:0x031e, B:167:0x0328, B:166:0x0325, B:168:0x032d, B:170:0x0333, B:175:0x0356, B:177:0x0364, B:179:0x0383, B:178:0x0370, B:180:0x038b), top: B:293:0x019e }] */
    /* JADX WARN: Code duplicated, block: B:158:0x02e4 A[Catch: all -> 0x02cf, TryCatch #29 {all -> 0x02cf, blocks: (B:198:0x03b7, B:200:0x03be, B:203:0x03c5, B:206:0x03cc, B:209:0x03d3, B:210:0x03d6, B:145:0x02c4, B:147:0x02cb, B:152:0x02d6, B:155:0x02dd, B:158:0x02e4, B:159:0x02e7, B:161:0x02f0, B:163:0x030c, B:165:0x031e, B:167:0x0328, B:166:0x0325, B:168:0x032d, B:170:0x0333, B:175:0x0356, B:177:0x0364, B:179:0x0383, B:178:0x0370, B:180:0x038b), top: B:293:0x019e }] */
    /* JADX WARN: Code duplicated, block: B:161:0x02f0 A[Catch: all -> 0x02cf, TryCatch #29 {all -> 0x02cf, blocks: (B:198:0x03b7, B:200:0x03be, B:203:0x03c5, B:206:0x03cc, B:209:0x03d3, B:210:0x03d6, B:145:0x02c4, B:147:0x02cb, B:152:0x02d6, B:155:0x02dd, B:158:0x02e4, B:159:0x02e7, B:161:0x02f0, B:163:0x030c, B:165:0x031e, B:167:0x0328, B:166:0x0325, B:168:0x032d, B:170:0x0333, B:175:0x0356, B:177:0x0364, B:179:0x0383, B:178:0x0370, B:180:0x038b), top: B:293:0x019e }] */
    /* JADX WARN: Code duplicated, block: B:163:0x030c A[Catch: all -> 0x02cf, TryCatch #29 {all -> 0x02cf, blocks: (B:198:0x03b7, B:200:0x03be, B:203:0x03c5, B:206:0x03cc, B:209:0x03d3, B:210:0x03d6, B:145:0x02c4, B:147:0x02cb, B:152:0x02d6, B:155:0x02dd, B:158:0x02e4, B:159:0x02e7, B:161:0x02f0, B:163:0x030c, B:165:0x031e, B:167:0x0328, B:166:0x0325, B:168:0x032d, B:170:0x0333, B:175:0x0356, B:177:0x0364, B:179:0x0383, B:178:0x0370, B:180:0x038b), top: B:293:0x019e }] */
    /* JADX WARN: Code duplicated, block: B:165:0x031e A[Catch: all -> 0x02cf, TryCatch #29 {all -> 0x02cf, blocks: (B:198:0x03b7, B:200:0x03be, B:203:0x03c5, B:206:0x03cc, B:209:0x03d3, B:210:0x03d6, B:145:0x02c4, B:147:0x02cb, B:152:0x02d6, B:155:0x02dd, B:158:0x02e4, B:159:0x02e7, B:161:0x02f0, B:163:0x030c, B:165:0x031e, B:167:0x0328, B:166:0x0325, B:168:0x032d, B:170:0x0333, B:175:0x0356, B:177:0x0364, B:179:0x0383, B:178:0x0370, B:180:0x038b), top: B:293:0x019e }] */
    /* JADX WARN: Code duplicated, block: B:166:0x0325 A[Catch: all -> 0x02cf, TryCatch #29 {all -> 0x02cf, blocks: (B:198:0x03b7, B:200:0x03be, B:203:0x03c5, B:206:0x03cc, B:209:0x03d3, B:210:0x03d6, B:145:0x02c4, B:147:0x02cb, B:152:0x02d6, B:155:0x02dd, B:158:0x02e4, B:159:0x02e7, B:161:0x02f0, B:163:0x030c, B:165:0x031e, B:167:0x0328, B:166:0x0325, B:168:0x032d, B:170:0x0333, B:175:0x0356, B:177:0x0364, B:179:0x0383, B:178:0x0370, B:180:0x038b), top: B:293:0x019e }] */
    /* JADX WARN: Code duplicated, block: B:170:0x0333 A[Catch: all -> 0x02cf, TRY_LEAVE, TryCatch #29 {all -> 0x02cf, blocks: (B:198:0x03b7, B:200:0x03be, B:203:0x03c5, B:206:0x03cc, B:209:0x03d3, B:210:0x03d6, B:145:0x02c4, B:147:0x02cb, B:152:0x02d6, B:155:0x02dd, B:158:0x02e4, B:159:0x02e7, B:161:0x02f0, B:163:0x030c, B:165:0x031e, B:167:0x0328, B:166:0x0325, B:168:0x032d, B:170:0x0333, B:175:0x0356, B:177:0x0364, B:179:0x0383, B:178:0x0370, B:180:0x038b), top: B:293:0x019e }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0356 A[Catch: all -> 0x02cf, TRY_ENTER, TryCatch #29 {all -> 0x02cf, blocks: (B:198:0x03b7, B:200:0x03be, B:203:0x03c5, B:206:0x03cc, B:209:0x03d3, B:210:0x03d6, B:145:0x02c4, B:147:0x02cb, B:152:0x02d6, B:155:0x02dd, B:158:0x02e4, B:159:0x02e7, B:161:0x02f0, B:163:0x030c, B:165:0x031e, B:167:0x0328, B:166:0x0325, B:168:0x032d, B:170:0x0333, B:175:0x0356, B:177:0x0364, B:179:0x0383, B:178:0x0370, B:180:0x038b), top: B:293:0x019e }] */
    /* JADX WARN: Code duplicated, block: B:177:0x0364 A[Catch: all -> 0x02cf, TryCatch #29 {all -> 0x02cf, blocks: (B:198:0x03b7, B:200:0x03be, B:203:0x03c5, B:206:0x03cc, B:209:0x03d3, B:210:0x03d6, B:145:0x02c4, B:147:0x02cb, B:152:0x02d6, B:155:0x02dd, B:158:0x02e4, B:159:0x02e7, B:161:0x02f0, B:163:0x030c, B:165:0x031e, B:167:0x0328, B:166:0x0325, B:168:0x032d, B:170:0x0333, B:175:0x0356, B:177:0x0364, B:179:0x0383, B:178:0x0370, B:180:0x038b), top: B:293:0x019e }] */
    /* JADX WARN: Code duplicated, block: B:178:0x0370 A[Catch: all -> 0x02cf, TryCatch #29 {all -> 0x02cf, blocks: (B:198:0x03b7, B:200:0x03be, B:203:0x03c5, B:206:0x03cc, B:209:0x03d3, B:210:0x03d6, B:145:0x02c4, B:147:0x02cb, B:152:0x02d6, B:155:0x02dd, B:158:0x02e4, B:159:0x02e7, B:161:0x02f0, B:163:0x030c, B:165:0x031e, B:167:0x0328, B:166:0x0325, B:168:0x032d, B:170:0x0333, B:175:0x0356, B:177:0x0364, B:179:0x0383, B:178:0x0370, B:180:0x038b), top: B:293:0x019e }] */
    /* JADX WARN: Code duplicated, block: B:180:0x038b A[Catch: all -> 0x02cf, TRY_LEAVE, TryCatch #29 {all -> 0x02cf, blocks: (B:198:0x03b7, B:200:0x03be, B:203:0x03c5, B:206:0x03cc, B:209:0x03d3, B:210:0x03d6, B:145:0x02c4, B:147:0x02cb, B:152:0x02d6, B:155:0x02dd, B:158:0x02e4, B:159:0x02e7, B:161:0x02f0, B:163:0x030c, B:165:0x031e, B:167:0x0328, B:166:0x0325, B:168:0x032d, B:170:0x0333, B:175:0x0356, B:177:0x0364, B:179:0x0383, B:178:0x0370, B:180:0x038b), top: B:293:0x019e }] */
    /* JADX WARN: Code duplicated, block: B:200:0x03be A[Catch: all -> 0x02cf, TryCatch #29 {all -> 0x02cf, blocks: (B:198:0x03b7, B:200:0x03be, B:203:0x03c5, B:206:0x03cc, B:209:0x03d3, B:210:0x03d6, B:145:0x02c4, B:147:0x02cb, B:152:0x02d6, B:155:0x02dd, B:158:0x02e4, B:159:0x02e7, B:161:0x02f0, B:163:0x030c, B:165:0x031e, B:167:0x0328, B:166:0x0325, B:168:0x032d, B:170:0x0333, B:175:0x0356, B:177:0x0364, B:179:0x0383, B:178:0x0370, B:180:0x038b), top: B:293:0x019e }] */
    /* JADX WARN: Code duplicated, block: B:203:0x03c5 A[Catch: all -> 0x02cf, TryCatch #29 {all -> 0x02cf, blocks: (B:198:0x03b7, B:200:0x03be, B:203:0x03c5, B:206:0x03cc, B:209:0x03d3, B:210:0x03d6, B:145:0x02c4, B:147:0x02cb, B:152:0x02d6, B:155:0x02dd, B:158:0x02e4, B:159:0x02e7, B:161:0x02f0, B:163:0x030c, B:165:0x031e, B:167:0x0328, B:166:0x0325, B:168:0x032d, B:170:0x0333, B:175:0x0356, B:177:0x0364, B:179:0x0383, B:178:0x0370, B:180:0x038b), top: B:293:0x019e }] */
    /* JADX WARN: Code duplicated, block: B:206:0x03cc A[Catch: all -> 0x02cf, TryCatch #29 {all -> 0x02cf, blocks: (B:198:0x03b7, B:200:0x03be, B:203:0x03c5, B:206:0x03cc, B:209:0x03d3, B:210:0x03d6, B:145:0x02c4, B:147:0x02cb, B:152:0x02d6, B:155:0x02dd, B:158:0x02e4, B:159:0x02e7, B:161:0x02f0, B:163:0x030c, B:165:0x031e, B:167:0x0328, B:166:0x0325, B:168:0x032d, B:170:0x0333, B:175:0x0356, B:177:0x0364, B:179:0x0383, B:178:0x0370, B:180:0x038b), top: B:293:0x019e }] */
    /* JADX WARN: Code duplicated, block: B:209:0x03d3 A[Catch: all -> 0x02cf, TryCatch #29 {all -> 0x02cf, blocks: (B:198:0x03b7, B:200:0x03be, B:203:0x03c5, B:206:0x03cc, B:209:0x03d3, B:210:0x03d6, B:145:0x02c4, B:147:0x02cb, B:152:0x02d6, B:155:0x02dd, B:158:0x02e4, B:159:0x02e7, B:161:0x02f0, B:163:0x030c, B:165:0x031e, B:167:0x0328, B:166:0x0325, B:168:0x032d, B:170:0x0333, B:175:0x0356, B:177:0x0364, B:179:0x0383, B:178:0x0370, B:180:0x038b), top: B:293:0x019e }] */
    /* JADX WARN: Code duplicated, block: B:225:0x041e  */
    /* JADX WARN: Code duplicated, block: B:231:0x048f  */
    /* JADX WARN: Code duplicated, block: B:234:0x049c  */
    /* JADX WARN: Code duplicated, block: B:237:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:240:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:243:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:245:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:248:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:251:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:281:0x022f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:287:0x023e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:324:0x043d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:0x042a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:89:0x01de A[Catch: all -> 0x01c1, TryCatch #22 {all -> 0x01c1, blocks: (B:72:0x01a8, B:74:0x01ac, B:76:0x01b2, B:79:0x01ba, B:85:0x01d0, B:86:0x01d3, B:87:0x01d8, B:89:0x01de, B:90:0x01f0), top: B:285:0x01a8 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0228 A[Catch: all -> 0x0239, TRY_LEAVE, TryCatch #19 {all -> 0x0239, blocks: (B:96:0x0222, B:98:0x0228), top: B:283:0x0222 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [int] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    static {
        InternalLogger internalLogger;
        boolean z;
        String[] strArr;
        ?? r1;
        boolean z2;
        boolean z3;
        String[] strArr2;
        ?? r2;
        LinkedHashSet linkedHashSet;
        List<String> listUnmodifiableList;
        LinkedHashSet linkedHashSet2;
        boolean z4;
        Set<String> setUnmodifiableSet;
        InternalLogger internalLogger2;
        boolean z5;
        boolean z6;
        long jNewSSL;
        long bio;
        long privateKey;
        long x509Chain;
        long bio2;
        String[] ciphers;
        int length;
        int i;
        boolean z7;
        PemPrivateKey pemPrivateKeyValueOf;
        boolean z8;
        String str;
        String[] strArrSplit;
        LinkedHashSet linkedHashSet3;
        LinkedHashSet linkedHashSet4;
        LinkedHashSet linkedHashSet5;
        int length2;
        ?? r13;
        String[] strArr3;
        String[] strArr4;
        String str2;
        String openSsl;
        boolean z9;
        boolean z10;
        boolean zContains;
        boolean z11;
        String str3;
        String str4 = "io.netty.handler.ssl.openssl.useKeyManagerFactory";
        InternalLogger internalLoggerFactory = InternalLoggerFactory.getInstance((Class<?>) OpenSsl.class);
        logger = internalLoggerFactory;
        DEFAULT_NAMED_GROUPS = new String[]{"x25519", "secp256r1", "secp384r1", "secp521r1"};
        boolean z12 = false;
        boolean z13 = false;
        if (SystemPropertyUtil.getBoolean("io.netty.handler.ssl.noOpenSsl", false)) {
            th = new UnsupportedOperationException("OpenSSL was explicit disabled with -Dio.netty.handler.ssl.noOpenSsl=true");
            internalLoggerFactory.debug("netty-tcnative explicit disabled; OpenSslEngine will be unavailable.", th);
        } else {
            try {
                Class.forName("io.netty.internal.tcnative.SSLContext", false, PlatformDependent.getClassLoader(OpenSsl.class));
                th = null;
            } catch (ClassNotFoundException e) {
                th = e;
                internalLoggerFactory = logger;
                internalLoggerFactory.debug("netty-tcnative not in the classpath; OpenSslEngine will be unavailable.");
            }
            if (th == null) {
                try {
                    loadTcNative();
                } catch (Throwable th) {
                    th = th;
                    logger.debug("Failed to load netty-tcnative; OpenSslEngine will be unavailable, unless the application has already loaded the symbols by some other means. See https://netty.io/wiki/forked-tomcat-native.html for more information.", th);
                }
                Throwable th2 = th;
                try {
                    String str5 = SystemPropertyUtil.get("io.netty.handler.ssl.openssl.engine", null);
                    if (str5 == null) {
                        internalLogger = logger;
                        internalLogger.debug("Initialize netty-tcnative using engine: 'default'");
                    } else {
                        internalLogger = logger;
                        internalLogger.debug("Initialize netty-tcnative using engine: '{}'", str5);
                    }
                    initializeTcNative(str5);
                    internalLoggerFactory = internalLogger;
                    th = null;
                } catch (Throwable th3) {
                    if (th2 == null) {
                        th2 = th3;
                    }
                    InternalLogger internalLogger3 = logger;
                    internalLogger3.debug("Failed to initialize netty-tcnative; OpenSslEngine will be unavailable. See https://netty.io/wiki/forked-tomcat-native.html for more information.", th3);
                    th = th2;
                    internalLoggerFactory = internalLogger3;
                }
            }
        }
        UNAVAILABILITY_CAUSE = th;
        CLIENT_DEFAULT_PROTOCOLS = defaultProtocols("jdk.tls.client.protocols");
        SERVER_DEFAULT_PROTOCOLS = defaultProtocols("jdk.tls.server.protocols");
        if (th != null) {
            DEFAULT_CIPHERS = Collections.EMPTY_LIST;
            Set<String> set = Collections.EMPTY_SET;
            AVAILABLE_OPENSSL_CIPHER_SUITES = set;
            AVAILABLE_JAVA_CIPHER_SUITES = set;
            AVAILABLE_CIPHER_SUITES = set;
            SUPPORTS_KEYMANAGER_FACTORY = false;
            USE_KEYMANAGER_FACTORY = false;
            SUPPORTED_PROTOCOLS_SET = set;
            SUPPORTS_OCSP = false;
            TLSV13_SUPPORTED = false;
            IS_BORINGSSL = false;
            EXTRA_SUPPORTED_TLS_1_3_CIPHERS = EmptyArrays.EMPTY_STRINGS;
            EXTRA_SUPPORTED_TLS_1_3_CIPHERS_STRING = "";
            NAMED_GROUPS = DEFAULT_NAMED_GROUPS;
            JAVAX_CERTIFICATE_CREATION_SUPPORTED = false;
            return;
        }
        internalLoggerFactory.debug("netty-tcnative using native library: {}", SSL.versionString());
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet6 = new LinkedHashSet(128);
        String[] strArr5 = DEFAULT_NAMED_GROUPS;
        LinkedHashSet linkedHashSet7 = new LinkedHashSet(strArr5.length);
        for (String str6 : strArr5) {
            linkedHashSet7.add(GroupsConverter.toOpenSsl(str6));
        }
        boolean zEquals = "BoringSSL".equals(versionString());
        IS_BORINGSSL = zEquals;
        if (zEquals) {
            String[] strArr6 = {Ciphers.TLS_AES_128_GCM_SHA256, Ciphers.TLS_AES_256_GCM_SHA384, Ciphers.TLS_CHACHA20_POLY1305_SHA256};
            EXTRA_SUPPORTED_TLS_1_3_CIPHERS = strArr6;
            StringBuilder sb = new StringBuilder(128);
            for (String str7 : strArr6) {
                sb.append(str7);
                sb.append(ServerSentEventKt.COLON);
            }
            sb.setLength(sb.length() - 1);
            EXTRA_SUPPORTED_TLS_1_3_CIPHERS_STRING = sb.toString();
        } else {
            EXTRA_SUPPORTED_TLS_1_3_CIPHERS = EmptyArrays.EMPTY_STRINGS;
            EXTRA_SUPPORTED_TLS_1_3_CIPHERS_STRING = "";
        }
        try {
            long jMake = SSLContext.make(63, 1);
            Iterator it = linkedHashSet7.iterator();
            while (it.hasNext()) {
                try {
                    if (!SSLContext.setCurvesList(jMake, new String[]{(String) it.next()})) {
                        it.remove();
                    }
                } catch (Exception e2) {
                    e = e2;
                    r1 = 0;
                    z13 = false;
                    z = false;
                    strArr = strArr5;
                    z2 = false;
                    logger.warn("Failed to get the list of available OpenSSL cipher suites.", (Throwable) e);
                    strArr2 = strArr;
                    r2 = r1;
                    z3 = z2;
                    NAMED_GROUPS = strArr2;
                    Set<String> setUnmodifiableSet2 = Collections.unmodifiableSet(linkedHashSet6);
                    AVAILABLE_OPENSSL_CIPHER_SUITES = setUnmodifiableSet2;
                    linkedHashSet = new LinkedHashSet(setUnmodifiableSet2.size() * 2);
                    for (String str8 : setUnmodifiableSet2) {
                        if (SslUtils.isTLSv13Cipher(str8)) {
                            linkedHashSet.add(str8);
                        } else {
                            linkedHashSet.add(CipherSuiteConverter.toJava(str8, "TLS"));
                            linkedHashSet.add(CipherSuiteConverter.toJava(str8, ch.qos.logback.core.net.ssl.SSL.DEFAULT_PROTOCOL));
                        }
                    }
                    SslUtils.addIfSupported(linkedHashSet, arrayList, SslUtils.DEFAULT_CIPHER_SUITES);
                    SslUtils.addIfSupported(linkedHashSet, arrayList, SslUtils.TLSV13_CIPHER_SUITES);
                    SslUtils.addIfSupported(linkedHashSet, arrayList, EXTRA_SUPPORTED_TLS_1_3_CIPHERS);
                    SslUtils.useFallbackCiphersIfDefaultIsEmpty(arrayList, linkedHashSet);
                    listUnmodifiableList = Collections.unmodifiableList(arrayList);
                    DEFAULT_CIPHERS = listUnmodifiableList;
                    Set<String> setUnmodifiableSet3 = Collections.unmodifiableSet(linkedHashSet);
                    AVAILABLE_JAVA_CIPHER_SUITES = setUnmodifiableSet3;
                    Set<String> set2 = AVAILABLE_OPENSSL_CIPHER_SUITES;
                    LinkedHashSet linkedHashSet8 = new LinkedHashSet(setUnmodifiableSet3.size() + set2.size());
                    linkedHashSet8.addAll(set2);
                    linkedHashSet8.addAll(setUnmodifiableSet3);
                    AVAILABLE_CIPHER_SUITES = linkedHashSet8;
                    SUPPORTS_KEYMANAGER_FACTORY = z13;
                    USE_KEYMANAGER_FACTORY = r2;
                    linkedHashSet2 = new LinkedHashSet(6);
                    linkedHashSet2.add(SslProtocols.SSL_v2_HELLO);
                    if (doesSupportProtocol(1, SSL.SSL_OP_NO_SSLv2)) {
                        linkedHashSet2.add(SslProtocols.SSL_v2);
                    }
                    if (doesSupportProtocol(2, SSL.SSL_OP_NO_SSLv3)) {
                        linkedHashSet2.add(SslProtocols.SSL_v3);
                    }
                    if (doesSupportProtocol(4, SSL.SSL_OP_NO_TLSv1)) {
                        linkedHashSet2.add(SslProtocols.TLS_v1);
                    }
                    if (doesSupportProtocol(8, SSL.SSL_OP_NO_TLSv1_1)) {
                        linkedHashSet2.add(SslProtocols.TLS_v1_1);
                    }
                    if (doesSupportProtocol(16, SSL.SSL_OP_NO_TLSv1_2)) {
                        linkedHashSet2.add(SslProtocols.TLS_v1_2);
                    }
                    if (z3) {
                        z4 = true;
                        TLSV13_SUPPORTED = z;
                    } else {
                        z4 = true;
                        TLSV13_SUPPORTED = z;
                    }
                    setUnmodifiableSet = Collections.unmodifiableSet(linkedHashSet2);
                    SUPPORTED_PROTOCOLS_SET = setUnmodifiableSet;
                    SUPPORTS_OCSP = doesSupportOcsp();
                    internalLogger2 = logger;
                    if (internalLogger2.isDebugEnabled()) {
                        internalLogger2.debug("Supported protocols (OpenSSL): {} ", setUnmodifiableSet);
                        internalLogger2.debug("Default cipher suites (OpenSSL): {}", listUnmodifiableList);
                    }
                    X509Certificate.getInstance("-----BEGIN CERTIFICATE-----\nMIICrjCCAZagAwIBAgIIdSvQPv1QAZQwDQYJKoZIhvcNAQELBQAwFjEUMBIGA1UEAxMLZXhhbXBs\nZS5jb20wIBcNMTgwNDA2MjIwNjU5WhgPOTk5OTEyMzEyMzU5NTlaMBYxFDASBgNVBAMTC2V4YW1w\nbGUuY29tMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAggbWsmDQ6zNzRZ5AW8E3eoGl\nqWvOBDb5Fs1oBRrVQHuYmVAoaqwDzXYJ0LOwa293AgWEQ1jpcbZ2hpoYQzqEZBTLnFhMrhRFlH6K\nbJND8Y33kZ/iSVBBDuGbdSbJShlM+4WwQ9IAso4MZ4vW3S1iv5fGGpLgbtXRmBf/RU8omN0Gijlv\nWlLWHWijLN8xQtySFuBQ7ssW8RcKAary3pUm6UUQB+Co6lnfti0Tzag8PgjhAJq2Z3wbsGRnP2YS\nvYoaK6qzmHXRYlp/PxrjBAZAmkLJs4YTm/XFF+fkeYx4i9zqHbyone5yerRibsHaXZWLnUL+rFoe\nMdKvr0VS3sGmhQIDAQABMA0GCSqGSIb3DQEBCwUAA4IBAQADQi441pKmXf9FvUV5EHU4v8nJT9Iq\nyqwsKwXnr7AsUlDGHBD7jGrjAXnG5rGxuNKBQ35wRxJATKrUtyaquFUL6H8O6aGQehiFTk6zmPbe\n12Gu44vqqTgIUxnv3JQJiox8S2hMxsSddpeCmSdvmalvD6WG4NthH6B9ZaBEiep1+0s0RUaBYn73\nI7CCUaAtbjfR6pcJjrFk5ei7uwdQZFSJtkP2z8r7zfeANJddAKFlkaMWn7u+OIVuB4XPooWicObk\nNAHFtP65bocUYnDpTVdiyvn8DdqyZ/EO8n1bBKBzuSLplk2msW4pdgaFgY7Vw/0wzcFXfUXmL1uy\nG8sQD/wx\n-----END CERTIFICATE-----".getBytes(CharsetUtil.US_ASCII));
                    z5 = z4;
                    JAVAX_CERTIFICATE_CREATION_SUPPORTED = z5;
                }
            }
            String[] strArr7 = (String[]) linkedHashSet7.toArray(EmptyArrays.EMPTY_STRINGS);
            try {
                if (SslProvider.isTlsv13Supported(SslProvider.JDK)) {
                    try {
                        StringBuilder sb2 = new StringBuilder();
                        Iterator<String> it2 = SslUtils.TLSV13_CIPHERS.iterator();
                        while (it2.hasNext()) {
                            String openSsl2 = CipherSuiteConverter.toOpenSsl(it2.next(), IS_BORINGSSL);
                            if (openSsl2 != null) {
                                sb2.append(openSsl2);
                                sb2.append(CoreConstants.COLON_CHAR);
                            }
                        }
                        if (sb2.length() == 0) {
                            z6 = false;
                        } else {
                            sb2.setLength(sb2.length() - 1);
                            SSLContext.setCipherSuite(jMake, sb2.toString(), true);
                            z6 = true;
                        }
                        z2 = z6;
                    } catch (Exception unused) {
                        z2 = false;
                    } catch (Throwable th4) {
                        th = th4;
                        strArr = strArr7;
                        r1 = 0;
                        z13 = false;
                        z2 = false;
                        z = false;
                        try {
                            SSLContext.free(jMake);
                            throw th;
                        } catch (Exception e3) {
                            e = e3;
                            logger.warn("Failed to get the list of available OpenSSL cipher suites.", (Throwable) e);
                            strArr2 = strArr;
                            r2 = r1;
                            z3 = z2;
                            NAMED_GROUPS = strArr2;
                            Set<String> setUnmodifiableSet4 = Collections.unmodifiableSet(linkedHashSet6);
                            AVAILABLE_OPENSSL_CIPHER_SUITES = setUnmodifiableSet4;
                            linkedHashSet = new LinkedHashSet(setUnmodifiableSet4.size() * 2);
                            while (r0.hasNext()) {
                                if (SslUtils.isTLSv13Cipher(str8)) {
                                    linkedHashSet.add(CipherSuiteConverter.toJava(str8, "TLS"));
                                    linkedHashSet.add(CipherSuiteConverter.toJava(str8, ch.qos.logback.core.net.ssl.SSL.DEFAULT_PROTOCOL));
                                } else {
                                    linkedHashSet.add(str8);
                                }
                            }
                            SslUtils.addIfSupported(linkedHashSet, arrayList, SslUtils.DEFAULT_CIPHER_SUITES);
                            SslUtils.addIfSupported(linkedHashSet, arrayList, SslUtils.TLSV13_CIPHER_SUITES);
                            SslUtils.addIfSupported(linkedHashSet, arrayList, EXTRA_SUPPORTED_TLS_1_3_CIPHERS);
                            SslUtils.useFallbackCiphersIfDefaultIsEmpty(arrayList, linkedHashSet);
                            listUnmodifiableList = Collections.unmodifiableList(arrayList);
                            DEFAULT_CIPHERS = listUnmodifiableList;
                            Set<String> setUnmodifiableSet5 = Collections.unmodifiableSet(linkedHashSet);
                            AVAILABLE_JAVA_CIPHER_SUITES = setUnmodifiableSet5;
                            Set<String> set3 = AVAILABLE_OPENSSL_CIPHER_SUITES;
                            LinkedHashSet linkedHashSet9 = new LinkedHashSet(setUnmodifiableSet5.size() + set3.size());
                            linkedHashSet9.addAll(set3);
                            linkedHashSet9.addAll(setUnmodifiableSet5);
                            AVAILABLE_CIPHER_SUITES = linkedHashSet9;
                            SUPPORTS_KEYMANAGER_FACTORY = z13;
                            USE_KEYMANAGER_FACTORY = r2;
                            linkedHashSet2 = new LinkedHashSet(6);
                            linkedHashSet2.add(SslProtocols.SSL_v2_HELLO);
                            if (doesSupportProtocol(1, SSL.SSL_OP_NO_SSLv2)) {
                                linkedHashSet2.add(SslProtocols.SSL_v2);
                            }
                            if (doesSupportProtocol(2, SSL.SSL_OP_NO_SSLv3)) {
                                linkedHashSet2.add(SslProtocols.SSL_v3);
                            }
                            if (doesSupportProtocol(4, SSL.SSL_OP_NO_TLSv1)) {
                                linkedHashSet2.add(SslProtocols.TLS_v1);
                            }
                            if (doesSupportProtocol(8, SSL.SSL_OP_NO_TLSv1_1)) {
                                linkedHashSet2.add(SslProtocols.TLS_v1_1);
                            }
                            if (doesSupportProtocol(16, SSL.SSL_OP_NO_TLSv1_2)) {
                                linkedHashSet2.add(SslProtocols.TLS_v1_2);
                            }
                            if (z3) {
                                z4 = true;
                                TLSV13_SUPPORTED = z;
                            } else {
                                z4 = true;
                                TLSV13_SUPPORTED = z;
                            }
                            setUnmodifiableSet = Collections.unmodifiableSet(linkedHashSet2);
                            SUPPORTED_PROTOCOLS_SET = setUnmodifiableSet;
                            SUPPORTS_OCSP = doesSupportOcsp();
                            internalLogger2 = logger;
                            if (internalLogger2.isDebugEnabled()) {
                                internalLogger2.debug("Supported protocols (OpenSSL): {} ", setUnmodifiableSet);
                                internalLogger2.debug("Default cipher suites (OpenSSL): {}", listUnmodifiableList);
                            }
                            X509Certificate.getInstance("-----BEGIN CERTIFICATE-----\nMIICrjCCAZagAwIBAgIIdSvQPv1QAZQwDQYJKoZIhvcNAQELBQAwFjEUMBIGA1UEAxMLZXhhbXBs\nZS5jb20wIBcNMTgwNDA2MjIwNjU5WhgPOTk5OTEyMzEyMzU5NTlaMBYxFDASBgNVBAMTC2V4YW1w\nbGUuY29tMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAggbWsmDQ6zNzRZ5AW8E3eoGl\nqWvOBDb5Fs1oBRrVQHuYmVAoaqwDzXYJ0LOwa293AgWEQ1jpcbZ2hpoYQzqEZBTLnFhMrhRFlH6K\nbJND8Y33kZ/iSVBBDuGbdSbJShlM+4WwQ9IAso4MZ4vW3S1iv5fGGpLgbtXRmBf/RU8omN0Gijlv\nWlLWHWijLN8xQtySFuBQ7ssW8RcKAary3pUm6UUQB+Co6lnfti0Tzag8PgjhAJq2Z3wbsGRnP2YS\nvYoaK6qzmHXRYlp/PxrjBAZAmkLJs4YTm/XFF+fkeYx4i9zqHbyone5yerRibsHaXZWLnUL+rFoe\nMdKvr0VS3sGmhQIDAQABMA0GCSqGSIb3DQEBCwUAA4IBAQADQi441pKmXf9FvUV5EHU4v8nJT9Iq\nyqwsKwXnr7AsUlDGHBD7jGrjAXnG5rGxuNKBQ35wRxJATKrUtyaquFUL6H8O6aGQehiFTk6zmPbe\n12Gu44vqqTgIUxnv3JQJiox8S2hMxsSddpeCmSdvmalvD6WG4NthH6B9ZaBEiep1+0s0RUaBYn73\nI7CCUaAtbjfR6pcJjrFk5ei7uwdQZFSJtkP2z8r7zfeANJddAKFlkaMWn7u+OIVuB4XPooWicObk\nNAHFtP65bocUYnDpTVdiyvn8DdqyZ/EO8n1bBKBzuSLplk2msW4pdgaFgY7Vw/0wzcFXfUXmL1uy\nG8sQD/wx\n-----END CERTIFICATE-----".getBytes(CharsetUtil.US_ASCII));
                            z5 = z4;
                            JAVAX_CERTIFICATE_CREATION_SUPPORTED = z5;
                        }
                    }
                    try {
                        SSLContext.setCipherSuite(jMake, "ALL", false);
                        jNewSSL = SSL.newSSL(jMake, true);
                        try {
                            try {
                                ciphers = SSL.getCiphers(jNewSSL);
                                length = ciphers.length;
                                i = 0;
                                while (i < length) {
                                    z = z12;
                                    try {
                                        str3 = ciphers[i];
                                        if (str3 != null && !str3.isEmpty() && !linkedHashSet6.contains(str3) && (z2 || !SslUtils.isTLSv13Cipher(str3))) {
                                            linkedHashSet6.add(str3);
                                        }
                                        i++;
                                        z12 = z;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        bio2 = 0;
                                        x509Chain = 0;
                                        privateKey = 0;
                                        bio = 0;
                                        SSL.freeSSL(jNewSSL);
                                        if (bio != 0) {
                                            SSL.freeBIO(bio);
                                        }
                                        if (bio2 != 0) {
                                            SSL.freeBIO(bio2);
                                        }
                                        if (x509Chain != 0) {
                                            SSL.freeX509Chain(x509Chain);
                                        }
                                        if (privateKey != 0) {
                                            SSL.freePrivateKey(privateKey);
                                        }
                                        throw th;
                                    }
                                }
                                z = z12;
                                z7 = IS_BORINGSSL;
                                if (z7) {
                                    Collections.addAll(linkedHashSet6, EXTRA_SUPPORTED_TLS_1_3_CIPHERS);
                                    Collections.addAll(linkedHashSet6, "AEAD-AES128-GCM-SHA256", "AEAD-AES256-GCM-SHA384", "AEAD-CHACHA20-POLY1305-SHA256");
                                }
                                pemPrivateKeyValueOf = PemPrivateKey.valueOf("-----BEGIN PRIVATE KEY-----\nMIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCCBtayYNDrM3NFnkBbwTd6gaWp\na84ENvkWzWgFGtVAe5iZUChqrAPNdgnQs7Brb3cCBYRDWOlxtnaGmhhDOoRkFMucWEyuFEWUfops\nk0PxjfeRn+JJUEEO4Zt1JslKGUz7hbBD0gCyjgxni9bdLWK/l8YakuBu1dGYF/9FTyiY3QaKOW9a\nUtYdaKMs3zFC3JIW4FDuyxbxFwoBqvLelSbpRRAH4KjqWd+2LRPNqDw+COEAmrZnfBuwZGc/ZhK9\nihorqrOYddFiWn8/GuMEBkCaQsmzhhOb9cUX5+R5jHiL3OodvKid7nJ6tGJuwdpdlYudQv6sWh4x\n0q+vRVLewaaFAgMBAAECggEAP8tPJvFtTxhNJAkCloHz0D0vpDHqQBMgntlkgayqmBqLwhyb18pR\ni0qwgh7HHc7wWqOOQuSqlEnrWRrdcI6TSe8R/sErzfTQNoznKWIPYcI/hskk4sdnQ//Yn9/Jvnsv\nU/BBjOTJxtD+sQbhAl80JcA3R+5sArURQkfzzHOL/YMqzAsn5hTzp7HZCxUqBk3KaHRxV7NefeOE\nxlZuWSmxYWfbFIs4kx19/1t7h8CHQWezw+G60G2VBtSBBxDnhBWvqG6R/wpzJ3nEhPLLY9T+XIHe\nipzdMOOOUZorfIg7M+pyYPji+ZIZxIpY5OjrOzXHciAjRtr5Y7l99K1CG1LguQKBgQDrQfIMxxtZ\nvxU/1cRmUV9l7pt5bjV5R6byXq178LxPKVYNjdZ840Q0/OpZEVqaT1xKVi35ohP1QfNjxPLlHD+K\niDAR9z6zkwjIrbwPCnb5kuXy4lpwPcmmmkva25fI7qlpHtbcuQdoBdCfr/KkKaUCMPyY89LCXgEw\n5KTDj64UywKBgQCNfbO+eZLGzhiHhtNJurresCsIGWlInv322gL8CSfBMYl6eNfUTZvUDdFhPISL\nUljKWzXDrjw0ujFSPR0XhUGtiq89H+HUTuPPYv25gVXO+HTgBFZEPl4PpA+BUsSVZy0NddneyqLk\n42Wey9omY9Q8WsdNQS5cbUvy0uG6WFoX7wKBgQDZ1jpW8pa0x2bZsQsm4vo+3G5CRnZlUp+XlWt2\ndDcp5dC0xD1zbs1dc0NcLeGDOTDv9FSl7hok42iHXXq8AygjEm/QcuwwQ1nC2HxmQP5holAiUs4D\nWHM8PWs3wFYPzE459EBoKTxeaeP/uWAn+he8q7d5uWvSZlEcANs/6e77eQKBgD21Ar0hfFfj7mK8\n9E0FeRZBsqK3omkfnhcYgZC11Xa2SgT1yvs2Va2n0RcdM5kncr3eBZav2GYOhhAdwyBM55XuE/sO\neokDVutNeuZ6d5fqV96TRaRBpvgfTvvRwxZ9hvKF4Vz+9wfn/JvCwANaKmegF6ejs7pvmF3whq2k\ndrZVAoGAX5YxQ5XMTD0QbMAl7/6qp6S58xNoVdfCkmkj1ZLKaHKIjS/benkKGlySVQVPexPfnkZx\np/Vv9yyphBoudiTBS9Uog66ueLYZqpgxlM/6OhYg86Gm3U2ycvMxYjBM1NFiyze21AqAhI+HX+Ot\nmraV2/guSgDgZAhukRZzeQ2RucI=\n-----END PRIVATE KEY-----".getBytes(CharsetUtil.US_ASCII));
                                try {
                                    SSLContext.setCertificateCallback(jMake, (CertificateCallback) null);
                                    bio = ReferenceCountedOpenSslContext.toBIO(ByteBufAllocator.DEFAULT, selfSignedCertificate());
                                    try {
                                        x509Chain = SSL.parseX509Chain(bio);
                                        try {
                                            bio2 = ReferenceCountedOpenSslContext.toBIO(UnpooledByteBufAllocator.DEFAULT, pemPrivateKeyValueOf.retain());
                                            try {
                                                privateKey = SSL.parsePrivateKey(bio2, (String) null);
                                                try {
                                                    SSL.setKeyMaterial(jNewSSL, x509Chain, privateKey);
                                                    try {
                                                        zContains = SystemPropertyUtil.contains("io.netty.handler.ssl.openssl.useKeyManagerFactory");
                                                        if (z7) {
                                                            if (zContains) {
                                                                try {
                                                                    logger.info("System property 'io.netty.handler.ssl.openssl.useKeyManagerFactory' is deprecated and will be ignored when using BoringSSL");
                                                                } catch (Throwable unused2) {
                                                                    z9 = true;
                                                                    logger.debug("Failed to get useKeyManagerFactory system property.");
                                                                    z10 = z9;
                                                                }
                                                            }
                                                            z11 = true;
                                                            z10 = z11;
                                                            pemPrivateKeyValueOf.release();
                                                            z13 = true;
                                                            r1 = z10;
                                                            SSL.freeSSL(jNewSSL);
                                                            if (bio != 0) {
                                                                SSL.freeBIO(bio);
                                                            }
                                                            if (bio2 != 0) {
                                                                SSL.freeBIO(bio2);
                                                            }
                                                            if (x509Chain != 0) {
                                                                SSL.freeX509Chain(x509Chain);
                                                            }
                                                            if (privateKey != 0) {
                                                                SSL.freePrivateKey(privateKey);
                                                            }
                                                            str = SystemPropertyUtil.get("jdk.tls.namedGroups", null);
                                                            if (str != null) {
                                                                strArrSplit = str.split(",");
                                                                linkedHashSet3 = new LinkedHashSet(strArrSplit.length);
                                                                linkedHashSet4 = new LinkedHashSet(strArrSplit.length);
                                                                linkedHashSet5 = new LinkedHashSet();
                                                                length2 = strArrSplit.length;
                                                                for (r13 = z; r13 < length2; r13++) {
                                                                    str2 = strArrSplit[r13];
                                                                    openSsl = GroupsConverter.toOpenSsl(str2);
                                                                    String[] strArr8 = strArrSplit;
                                                                    if (SSLContext.setCurvesList(jMake, new String[]{openSsl})) {
                                                                        linkedHashSet4.add(openSsl);
                                                                        linkedHashSet3.add(str2);
                                                                    } else {
                                                                        linkedHashSet5.add(str2);
                                                                    }
                                                                    strArrSplit = strArr8;
                                                                }
                                                                if (linkedHashSet3.isEmpty()) {
                                                                    String[] strArr9 = EmptyArrays.EMPTY_STRINGS;
                                                                    strArr2 = (String[]) linkedHashSet7.toArray(strArr9);
                                                                    logger.info("All configured namedGroups are not supported: {}. Use default: {}.", Arrays.toString(linkedHashSet5.toArray(strArr9)), Arrays.toString(DEFAULT_NAMED_GROUPS));
                                                                } else {
                                                                    strArr3 = EmptyArrays.EMPTY_STRINGS;
                                                                    strArr4 = (String[]) linkedHashSet3.toArray(strArr3);
                                                                    if (linkedHashSet5.isEmpty()) {
                                                                        logger.info("Using configured namedGroups -D 'jdk.tls.namedGroup': {} ", Arrays.toString(strArr4));
                                                                    } else {
                                                                        logger.info("Using supported configured namedGroups: {}. Unsupported namedGroups: {}. ", Arrays.toString(strArr4), Arrays.toString(linkedHashSet5.toArray(strArr3)));
                                                                    }
                                                                    strArr2 = (String[]) linkedHashSet4.toArray(strArr3);
                                                                }
                                                            } else {
                                                                strArr2 = (String[]) linkedHashSet7.toArray(EmptyArrays.EMPTY_STRINGS);
                                                            }
                                                            SSLContext.free(jMake);
                                                            r2 = r1;
                                                            z3 = z2;
                                                        } else {
                                                            z11 = SystemPropertyUtil.getBoolean("io.netty.handler.ssl.openssl.useKeyManagerFactory", true);
                                                            if (zContains) {
                                                                try {
                                                                    logger.info("System property 'io.netty.handler.ssl.openssl.useKeyManagerFactory' is deprecated and so will be ignored in the future");
                                                                } catch (Throwable unused3) {
                                                                    z9 = z11;
                                                                    try {
                                                                        logger.debug("Failed to get useKeyManagerFactory system property.");
                                                                        z10 = z9;
                                                                    } catch (Exception e4) {
                                                                        e = e4;
                                                                        z8 = z9 ? 1 : 0;
                                                                        z13 = true;
                                                                        try {
                                                                            try {
                                                                                logger.debug("KeyManagerFactory not supported", (Throwable) e);
                                                                                try {
                                                                                    pemPrivateKeyValueOf.release();
                                                                                    r1 = z8;
                                                                                    SSL.freeSSL(jNewSSL);
                                                                                    if (bio != 0) {
                                                                                        SSL.freeBIO(bio);
                                                                                    }
                                                                                    if (bio2 != 0) {
                                                                                        SSL.freeBIO(bio2);
                                                                                    }
                                                                                    if (x509Chain != 0) {
                                                                                        SSL.freeX509Chain(x509Chain);
                                                                                    }
                                                                                    if (privateKey != 0) {
                                                                                        SSL.freePrivateKey(privateKey);
                                                                                    }
                                                                                    str = SystemPropertyUtil.get("jdk.tls.namedGroups", null);
                                                                                    if (str != null) {
                                                                                        strArrSplit = str.split(",");
                                                                                        linkedHashSet3 = new LinkedHashSet(strArrSplit.length);
                                                                                        linkedHashSet4 = new LinkedHashSet(strArrSplit.length);
                                                                                        linkedHashSet5 = new LinkedHashSet();
                                                                                        length2 = strArrSplit.length;
                                                                                        while (r13 < length2) {
                                                                                            str2 = strArrSplit[r13];
                                                                                            openSsl = GroupsConverter.toOpenSsl(str2);
                                                                                            String[] strArr10 = strArrSplit;
                                                                                            if (SSLContext.setCurvesList(jMake, new String[]{openSsl})) {
                                                                                                linkedHashSet4.add(openSsl);
                                                                                                linkedHashSet3.add(str2);
                                                                                            } else {
                                                                                                linkedHashSet5.add(str2);
                                                                                            }
                                                                                            strArrSplit = strArr10;
                                                                                        }
                                                                                        if (linkedHashSet3.isEmpty()) {
                                                                                            String[] strArr11 = EmptyArrays.EMPTY_STRINGS;
                                                                                            strArr2 = (String[]) linkedHashSet7.toArray(strArr11);
                                                                                            try {
                                                                                                logger.info("All configured namedGroups are not supported: {}. Use default: {}.", Arrays.toString(linkedHashSet5.toArray(strArr11)), Arrays.toString(DEFAULT_NAMED_GROUPS));
                                                                                            } catch (Throwable th6) {
                                                                                                th = th6;
                                                                                                strArr = strArr2;
                                                                                                r1 = r1;
                                                                                                z2 = z2;
                                                                                                SSLContext.free(jMake);
                                                                                                throw th;
                                                                                            }
                                                                                        } else {
                                                                                            strArr3 = EmptyArrays.EMPTY_STRINGS;
                                                                                            strArr4 = (String[]) linkedHashSet3.toArray(strArr3);
                                                                                            if (linkedHashSet5.isEmpty()) {
                                                                                                logger.info("Using configured namedGroups -D 'jdk.tls.namedGroup': {} ", Arrays.toString(strArr4));
                                                                                            } else {
                                                                                                logger.info("Using supported configured namedGroups: {}. Unsupported namedGroups: {}. ", Arrays.toString(strArr4), Arrays.toString(linkedHashSet5.toArray(strArr3)));
                                                                                            }
                                                                                            strArr2 = (String[]) linkedHashSet4.toArray(strArr3);
                                                                                        }
                                                                                    } else {
                                                                                        strArr2 = (String[]) linkedHashSet7.toArray(EmptyArrays.EMPTY_STRINGS);
                                                                                    }
                                                                                    try {
                                                                                        SSLContext.free(jMake);
                                                                                        r2 = r1;
                                                                                        z3 = z2;
                                                                                    } catch (Exception e5) {
                                                                                        e = e5;
                                                                                        strArr = strArr2;
                                                                                        logger.warn("Failed to get the list of available OpenSSL cipher suites.", (Throwable) e);
                                                                                        strArr2 = strArr;
                                                                                        r2 = r1;
                                                                                        z3 = z2;
                                                                                    }
                                                                                    NAMED_GROUPS = strArr2;
                                                                                    Set<String> setUnmodifiableSet6 = Collections.unmodifiableSet(linkedHashSet6);
                                                                                    AVAILABLE_OPENSSL_CIPHER_SUITES = setUnmodifiableSet6;
                                                                                    linkedHashSet = new LinkedHashSet(setUnmodifiableSet6.size() * 2);
                                                                                    while (r0.hasNext()) {
                                                                                        if (SslUtils.isTLSv13Cipher(str8)) {
                                                                                            linkedHashSet.add(CipherSuiteConverter.toJava(str8, "TLS"));
                                                                                            linkedHashSet.add(CipherSuiteConverter.toJava(str8, ch.qos.logback.core.net.ssl.SSL.DEFAULT_PROTOCOL));
                                                                                        } else {
                                                                                            linkedHashSet.add(str8);
                                                                                        }
                                                                                    }
                                                                                    SslUtils.addIfSupported(linkedHashSet, arrayList, SslUtils.DEFAULT_CIPHER_SUITES);
                                                                                    SslUtils.addIfSupported(linkedHashSet, arrayList, SslUtils.TLSV13_CIPHER_SUITES);
                                                                                    SslUtils.addIfSupported(linkedHashSet, arrayList, EXTRA_SUPPORTED_TLS_1_3_CIPHERS);
                                                                                    SslUtils.useFallbackCiphersIfDefaultIsEmpty(arrayList, linkedHashSet);
                                                                                    listUnmodifiableList = Collections.unmodifiableList(arrayList);
                                                                                    DEFAULT_CIPHERS = listUnmodifiableList;
                                                                                    Set<String> setUnmodifiableSet7 = Collections.unmodifiableSet(linkedHashSet);
                                                                                    AVAILABLE_JAVA_CIPHER_SUITES = setUnmodifiableSet7;
                                                                                    Set<String> set4 = AVAILABLE_OPENSSL_CIPHER_SUITES;
                                                                                    LinkedHashSet linkedHashSet10 = new LinkedHashSet(setUnmodifiableSet7.size() + set4.size());
                                                                                    linkedHashSet10.addAll(set4);
                                                                                    linkedHashSet10.addAll(setUnmodifiableSet7);
                                                                                    AVAILABLE_CIPHER_SUITES = linkedHashSet10;
                                                                                    SUPPORTS_KEYMANAGER_FACTORY = z13;
                                                                                    USE_KEYMANAGER_FACTORY = r2;
                                                                                    linkedHashSet2 = new LinkedHashSet(6);
                                                                                    linkedHashSet2.add(SslProtocols.SSL_v2_HELLO);
                                                                                    if (doesSupportProtocol(1, SSL.SSL_OP_NO_SSLv2)) {
                                                                                        linkedHashSet2.add(SslProtocols.SSL_v2);
                                                                                    }
                                                                                    if (doesSupportProtocol(2, SSL.SSL_OP_NO_SSLv3)) {
                                                                                        linkedHashSet2.add(SslProtocols.SSL_v3);
                                                                                    }
                                                                                    if (doesSupportProtocol(4, SSL.SSL_OP_NO_TLSv1)) {
                                                                                        linkedHashSet2.add(SslProtocols.TLS_v1);
                                                                                    }
                                                                                    if (doesSupportProtocol(8, SSL.SSL_OP_NO_TLSv1_1)) {
                                                                                        linkedHashSet2.add(SslProtocols.TLS_v1_1);
                                                                                    }
                                                                                    if (doesSupportProtocol(16, SSL.SSL_OP_NO_TLSv1_2)) {
                                                                                        linkedHashSet2.add(SslProtocols.TLS_v1_2);
                                                                                    }
                                                                                    if (z3) {
                                                                                        z4 = true;
                                                                                        TLSV13_SUPPORTED = z;
                                                                                    } else {
                                                                                        z4 = true;
                                                                                        TLSV13_SUPPORTED = z;
                                                                                    }
                                                                                    setUnmodifiableSet = Collections.unmodifiableSet(linkedHashSet2);
                                                                                    SUPPORTED_PROTOCOLS_SET = setUnmodifiableSet;
                                                                                    SUPPORTS_OCSP = doesSupportOcsp();
                                                                                    internalLogger2 = logger;
                                                                                    if (internalLogger2.isDebugEnabled()) {
                                                                                        internalLogger2.debug("Supported protocols (OpenSSL): {} ", setUnmodifiableSet);
                                                                                        internalLogger2.debug("Default cipher suites (OpenSSL): {}", listUnmodifiableList);
                                                                                    }
                                                                                    X509Certificate.getInstance("-----BEGIN CERTIFICATE-----\nMIICrjCCAZagAwIBAgIIdSvQPv1QAZQwDQYJKoZIhvcNAQELBQAwFjEUMBIGA1UEAxMLZXhhbXBs\nZS5jb20wIBcNMTgwNDA2MjIwNjU5WhgPOTk5OTEyMzEyMzU5NTlaMBYxFDASBgNVBAMTC2V4YW1w\nbGUuY29tMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAggbWsmDQ6zNzRZ5AW8E3eoGl\nqWvOBDb5Fs1oBRrVQHuYmVAoaqwDzXYJ0LOwa293AgWEQ1jpcbZ2hpoYQzqEZBTLnFhMrhRFlH6K\nbJND8Y33kZ/iSVBBDuGbdSbJShlM+4WwQ9IAso4MZ4vW3S1iv5fGGpLgbtXRmBf/RU8omN0Gijlv\nWlLWHWijLN8xQtySFuBQ7ssW8RcKAary3pUm6UUQB+Co6lnfti0Tzag8PgjhAJq2Z3wbsGRnP2YS\nvYoaK6qzmHXRYlp/PxrjBAZAmkLJs4YTm/XFF+fkeYx4i9zqHbyone5yerRibsHaXZWLnUL+rFoe\nMdKvr0VS3sGmhQIDAQABMA0GCSqGSIb3DQEBCwUAA4IBAQADQi441pKmXf9FvUV5EHU4v8nJT9Iq\nyqwsKwXnr7AsUlDGHBD7jGrjAXnG5rGxuNKBQ35wRxJATKrUtyaquFUL6H8O6aGQehiFTk6zmPbe\n12Gu44vqqTgIUxnv3JQJiox8S2hMxsSddpeCmSdvmalvD6WG4NthH6B9ZaBEiep1+0s0RUaBYn73\nI7CCUaAtbjfR6pcJjrFk5ei7uwdQZFSJtkP2z8r7zfeANJddAKFlkaMWn7u+OIVuB4XPooWicObk\nNAHFtP65bocUYnDpTVdiyvn8DdqyZ/EO8n1bBKBzuSLplk2msW4pdgaFgY7Vw/0wzcFXfUXmL1uy\nG8sQD/wx\n-----END CERTIFICATE-----".getBytes(CharsetUtil.US_ASCII));
                                                                                    z5 = z4;
                                                                                    JAVAX_CERTIFICATE_CREATION_SUPPORTED = z5;
                                                                                } catch (Throwable th7) {
                                                                                    th = th7;
                                                                                    SSL.freeSSL(jNewSSL);
                                                                                    if (bio != 0) {
                                                                                        SSL.freeBIO(bio);
                                                                                    }
                                                                                    if (bio2 != 0) {
                                                                                        SSL.freeBIO(bio2);
                                                                                    }
                                                                                    if (x509Chain != 0) {
                                                                                        SSL.freeX509Chain(x509Chain);
                                                                                    }
                                                                                    if (privateKey != 0) {
                                                                                        SSL.freePrivateKey(privateKey);
                                                                                    }
                                                                                    throw th;
                                                                                }
                                                                            } catch (Throwable th8) {
                                                                                th = th8;
                                                                                try {
                                                                                    pemPrivateKeyValueOf.release();
                                                                                    throw th;
                                                                                } catch (Throwable th9) {
                                                                                    th = th9;
                                                                                    SSL.freeSSL(jNewSSL);
                                                                                    if (bio != 0) {
                                                                                        SSL.freeBIO(bio);
                                                                                    }
                                                                                    if (bio2 != 0) {
                                                                                        SSL.freeBIO(bio2);
                                                                                    }
                                                                                    if (x509Chain != 0) {
                                                                                        SSL.freeX509Chain(x509Chain);
                                                                                    }
                                                                                    if (privateKey != 0) {
                                                                                        SSL.freePrivateKey(privateKey);
                                                                                    }
                                                                                    throw th;
                                                                                }
                                                                            }
                                                                        } catch (Throwable th10) {
                                                                            th = th10;
                                                                        }
                                                                    } catch (Throwable th11) {
                                                                        th = th11;
                                                                        pemPrivateKeyValueOf.release();
                                                                        throw th;
                                                                    }
                                                                }
                                                            }
                                                            z10 = z11;
                                                            try {
                                                                pemPrivateKeyValueOf.release();
                                                                z13 = true;
                                                                r1 = z10;
                                                                SSL.freeSSL(jNewSSL);
                                                                if (bio != 0) {
                                                                    SSL.freeBIO(bio);
                                                                }
                                                                if (bio2 != 0) {
                                                                    SSL.freeBIO(bio2);
                                                                }
                                                                if (x509Chain != 0) {
                                                                    SSL.freeX509Chain(x509Chain);
                                                                }
                                                                if (privateKey != 0) {
                                                                    SSL.freePrivateKey(privateKey);
                                                                }
                                                                str = SystemPropertyUtil.get("jdk.tls.namedGroups", null);
                                                                if (str != null) {
                                                                    strArrSplit = str.split(",");
                                                                    linkedHashSet3 = new LinkedHashSet(strArrSplit.length);
                                                                    linkedHashSet4 = new LinkedHashSet(strArrSplit.length);
                                                                    linkedHashSet5 = new LinkedHashSet();
                                                                    length2 = strArrSplit.length;
                                                                    while (r13 < length2) {
                                                                        str2 = strArrSplit[r13];
                                                                        openSsl = GroupsConverter.toOpenSsl(str2);
                                                                        String[] strArr12 = strArrSplit;
                                                                        if (SSLContext.setCurvesList(jMake, new String[]{openSsl})) {
                                                                            linkedHashSet4.add(openSsl);
                                                                            linkedHashSet3.add(str2);
                                                                        } else {
                                                                            linkedHashSet5.add(str2);
                                                                        }
                                                                        strArrSplit = strArr12;
                                                                    }
                                                                    if (linkedHashSet3.isEmpty()) {
                                                                        String[] strArr13 = EmptyArrays.EMPTY_STRINGS;
                                                                        strArr2 = (String[]) linkedHashSet7.toArray(strArr13);
                                                                        logger.info("All configured namedGroups are not supported: {}. Use default: {}.", Arrays.toString(linkedHashSet5.toArray(strArr13)), Arrays.toString(DEFAULT_NAMED_GROUPS));
                                                                    } else {
                                                                        strArr3 = EmptyArrays.EMPTY_STRINGS;
                                                                        strArr4 = (String[]) linkedHashSet3.toArray(strArr3);
                                                                        if (linkedHashSet5.isEmpty()) {
                                                                            logger.info("Using configured namedGroups -D 'jdk.tls.namedGroup': {} ", Arrays.toString(strArr4));
                                                                        } else {
                                                                            logger.info("Using supported configured namedGroups: {}. Unsupported namedGroups: {}. ", Arrays.toString(strArr4), Arrays.toString(linkedHashSet5.toArray(strArr3)));
                                                                        }
                                                                        strArr2 = (String[]) linkedHashSet4.toArray(strArr3);
                                                                    }
                                                                } else {
                                                                    strArr2 = (String[]) linkedHashSet7.toArray(EmptyArrays.EMPTY_STRINGS);
                                                                }
                                                                SSLContext.free(jMake);
                                                                r2 = r1;
                                                                z3 = z2;
                                                            } catch (Throwable th12) {
                                                                th = th12;
                                                                SSL.freeSSL(jNewSSL);
                                                                if (bio != 0) {
                                                                    SSL.freeBIO(bio);
                                                                }
                                                                if (bio2 != 0) {
                                                                    SSL.freeBIO(bio2);
                                                                }
                                                                if (x509Chain != 0) {
                                                                    SSL.freeX509Chain(x509Chain);
                                                                }
                                                                if (privateKey != 0) {
                                                                    SSL.freePrivateKey(privateKey);
                                                                }
                                                                throw th;
                                                            }
                                                        }
                                                    } catch (Throwable unused4) {
                                                        z9 = z;
                                                    }
                                                } catch (Exception e6) {
                                                    e = e6;
                                                    z13 = z;
                                                    z8 = z13;
                                                    logger.debug("KeyManagerFactory not supported", (Throwable) e);
                                                    pemPrivateKeyValueOf.release();
                                                    r1 = z8;
                                                    SSL.freeSSL(jNewSSL);
                                                    if (bio != 0) {
                                                        SSL.freeBIO(bio);
                                                    }
                                                    if (bio2 != 0) {
                                                        SSL.freeBIO(bio2);
                                                    }
                                                    if (x509Chain != 0) {
                                                        SSL.freeX509Chain(x509Chain);
                                                    }
                                                    if (privateKey != 0) {
                                                        SSL.freePrivateKey(privateKey);
                                                    }
                                                    str = SystemPropertyUtil.get("jdk.tls.namedGroups", null);
                                                    if (str != null) {
                                                        strArrSplit = str.split(",");
                                                        linkedHashSet3 = new LinkedHashSet(strArrSplit.length);
                                                        linkedHashSet4 = new LinkedHashSet(strArrSplit.length);
                                                        linkedHashSet5 = new LinkedHashSet();
                                                        length2 = strArrSplit.length;
                                                        while (r13 < length2) {
                                                            str2 = strArrSplit[r13];
                                                            openSsl = GroupsConverter.toOpenSsl(str2);
                                                            String[] strArr14 = strArrSplit;
                                                            if (SSLContext.setCurvesList(jMake, new String[]{openSsl})) {
                                                                linkedHashSet4.add(openSsl);
                                                                linkedHashSet3.add(str2);
                                                            } else {
                                                                linkedHashSet5.add(str2);
                                                            }
                                                            strArrSplit = strArr14;
                                                        }
                                                        if (linkedHashSet3.isEmpty()) {
                                                            String[] strArr15 = EmptyArrays.EMPTY_STRINGS;
                                                            strArr2 = (String[]) linkedHashSet7.toArray(strArr15);
                                                            logger.info("All configured namedGroups are not supported: {}. Use default: {}.", Arrays.toString(linkedHashSet5.toArray(strArr15)), Arrays.toString(DEFAULT_NAMED_GROUPS));
                                                        } else {
                                                            strArr3 = EmptyArrays.EMPTY_STRINGS;
                                                            strArr4 = (String[]) linkedHashSet3.toArray(strArr3);
                                                            if (linkedHashSet5.isEmpty()) {
                                                                logger.info("Using configured namedGroups -D 'jdk.tls.namedGroup': {} ", Arrays.toString(strArr4));
                                                            } else {
                                                                logger.info("Using supported configured namedGroups: {}. Unsupported namedGroups: {}. ", Arrays.toString(strArr4), Arrays.toString(linkedHashSet5.toArray(strArr3)));
                                                            }
                                                            strArr2 = (String[]) linkedHashSet4.toArray(strArr3);
                                                        }
                                                    } else {
                                                        strArr2 = (String[]) linkedHashSet7.toArray(EmptyArrays.EMPTY_STRINGS);
                                                    }
                                                    SSLContext.free(jMake);
                                                    r2 = r1;
                                                    z3 = z2;
                                                    NAMED_GROUPS = strArr2;
                                                    Set<String> setUnmodifiableSet8 = Collections.unmodifiableSet(linkedHashSet6);
                                                    AVAILABLE_OPENSSL_CIPHER_SUITES = setUnmodifiableSet8;
                                                    linkedHashSet = new LinkedHashSet(setUnmodifiableSet8.size() * 2);
                                                    while (r0.hasNext()) {
                                                        if (SslUtils.isTLSv13Cipher(str8)) {
                                                            linkedHashSet.add(CipherSuiteConverter.toJava(str8, "TLS"));
                                                            linkedHashSet.add(CipherSuiteConverter.toJava(str8, ch.qos.logback.core.net.ssl.SSL.DEFAULT_PROTOCOL));
                                                        } else {
                                                            linkedHashSet.add(str8);
                                                        }
                                                    }
                                                    SslUtils.addIfSupported(linkedHashSet, arrayList, SslUtils.DEFAULT_CIPHER_SUITES);
                                                    SslUtils.addIfSupported(linkedHashSet, arrayList, SslUtils.TLSV13_CIPHER_SUITES);
                                                    SslUtils.addIfSupported(linkedHashSet, arrayList, EXTRA_SUPPORTED_TLS_1_3_CIPHERS);
                                                    SslUtils.useFallbackCiphersIfDefaultIsEmpty(arrayList, linkedHashSet);
                                                    listUnmodifiableList = Collections.unmodifiableList(arrayList);
                                                    DEFAULT_CIPHERS = listUnmodifiableList;
                                                    Set<String> setUnmodifiableSet9 = Collections.unmodifiableSet(linkedHashSet);
                                                    AVAILABLE_JAVA_CIPHER_SUITES = setUnmodifiableSet9;
                                                    Set<String> set5 = AVAILABLE_OPENSSL_CIPHER_SUITES;
                                                    LinkedHashSet linkedHashSet11 = new LinkedHashSet(setUnmodifiableSet9.size() + set5.size());
                                                    linkedHashSet11.addAll(set5);
                                                    linkedHashSet11.addAll(setUnmodifiableSet9);
                                                    AVAILABLE_CIPHER_SUITES = linkedHashSet11;
                                                    SUPPORTS_KEYMANAGER_FACTORY = z13;
                                                    USE_KEYMANAGER_FACTORY = r2;
                                                    linkedHashSet2 = new LinkedHashSet(6);
                                                    linkedHashSet2.add(SslProtocols.SSL_v2_HELLO);
                                                    if (doesSupportProtocol(1, SSL.SSL_OP_NO_SSLv2)) {
                                                        linkedHashSet2.add(SslProtocols.SSL_v2);
                                                    }
                                                    if (doesSupportProtocol(2, SSL.SSL_OP_NO_SSLv3)) {
                                                        linkedHashSet2.add(SslProtocols.SSL_v3);
                                                    }
                                                    if (doesSupportProtocol(4, SSL.SSL_OP_NO_TLSv1)) {
                                                        linkedHashSet2.add(SslProtocols.TLS_v1);
                                                    }
                                                    if (doesSupportProtocol(8, SSL.SSL_OP_NO_TLSv1_1)) {
                                                        linkedHashSet2.add(SslProtocols.TLS_v1_1);
                                                    }
                                                    if (doesSupportProtocol(16, SSL.SSL_OP_NO_TLSv1_2)) {
                                                        linkedHashSet2.add(SslProtocols.TLS_v1_2);
                                                    }
                                                    if (z3) {
                                                        z4 = true;
                                                        TLSV13_SUPPORTED = z;
                                                    } else {
                                                        z4 = true;
                                                        TLSV13_SUPPORTED = z;
                                                    }
                                                    setUnmodifiableSet = Collections.unmodifiableSet(linkedHashSet2);
                                                    SUPPORTED_PROTOCOLS_SET = setUnmodifiableSet;
                                                    SUPPORTS_OCSP = doesSupportOcsp();
                                                    internalLogger2 = logger;
                                                    if (internalLogger2.isDebugEnabled()) {
                                                        internalLogger2.debug("Supported protocols (OpenSSL): {} ", setUnmodifiableSet);
                                                        internalLogger2.debug("Default cipher suites (OpenSSL): {}", listUnmodifiableList);
                                                    }
                                                    X509Certificate.getInstance("-----BEGIN CERTIFICATE-----\nMIICrjCCAZagAwIBAgIIdSvQPv1QAZQwDQYJKoZIhvcNAQELBQAwFjEUMBIGA1UEAxMLZXhhbXBs\nZS5jb20wIBcNMTgwNDA2MjIwNjU5WhgPOTk5OTEyMzEyMzU5NTlaMBYxFDASBgNVBAMTC2V4YW1w\nbGUuY29tMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAggbWsmDQ6zNzRZ5AW8E3eoGl\nqWvOBDb5Fs1oBRrVQHuYmVAoaqwDzXYJ0LOwa293AgWEQ1jpcbZ2hpoYQzqEZBTLnFhMrhRFlH6K\nbJND8Y33kZ/iSVBBDuGbdSbJShlM+4WwQ9IAso4MZ4vW3S1iv5fGGpLgbtXRmBf/RU8omN0Gijlv\nWlLWHWijLN8xQtySFuBQ7ssW8RcKAary3pUm6UUQB+Co6lnfti0Tzag8PgjhAJq2Z3wbsGRnP2YS\nvYoaK6qzmHXRYlp/PxrjBAZAmkLJs4YTm/XFF+fkeYx4i9zqHbyone5yerRibsHaXZWLnUL+rFoe\nMdKvr0VS3sGmhQIDAQABMA0GCSqGSIb3DQEBCwUAA4IBAQADQi441pKmXf9FvUV5EHU4v8nJT9Iq\nyqwsKwXnr7AsUlDGHBD7jGrjAXnG5rGxuNKBQ35wRxJATKrUtyaquFUL6H8O6aGQehiFTk6zmPbe\n12Gu44vqqTgIUxnv3JQJiox8S2hMxsSddpeCmSdvmalvD6WG4NthH6B9ZaBEiep1+0s0RUaBYn73\nI7CCUaAtbjfR6pcJjrFk5ei7uwdQZFSJtkP2z8r7zfeANJddAKFlkaMWn7u+OIVuB4XPooWicObk\nNAHFtP65bocUYnDpTVdiyvn8DdqyZ/EO8n1bBKBzuSLplk2msW4pdgaFgY7Vw/0wzcFXfUXmL1uy\nG8sQD/wx\n-----END CERTIFICATE-----".getBytes(CharsetUtil.US_ASCII));
                                                    z5 = z4;
                                                    JAVAX_CERTIFICATE_CREATION_SUPPORTED = z5;
                                                } catch (Throwable th13) {
                                                    th = th13;
                                                    pemPrivateKeyValueOf.release();
                                                    throw th;
                                                }
                                            } catch (Exception e7) {
                                                e = e7;
                                                privateKey = 0;
                                            } catch (Throwable th14) {
                                                th = th14;
                                                privateKey = 0;
                                            }
                                        } catch (Exception e8) {
                                            e = e8;
                                            bio2 = 0;
                                            privateKey = 0;
                                        } catch (Throwable th15) {
                                            th = th15;
                                            bio2 = 0;
                                            privateKey = 0;
                                        }
                                    } catch (Exception e9) {
                                        e = e9;
                                        bio2 = 0;
                                        x509Chain = 0;
                                        privateKey = 0;
                                    } catch (Throwable th16) {
                                        th = th16;
                                        bio2 = 0;
                                        x509Chain = 0;
                                        privateKey = 0;
                                    }
                                } catch (Exception e10) {
                                    e = e10;
                                    bio2 = 0;
                                    x509Chain = 0;
                                    privateKey = 0;
                                    bio = 0;
                                } catch (Throwable th17) {
                                    th = th17;
                                    bio2 = 0;
                                    x509Chain = 0;
                                    privateKey = 0;
                                    bio = 0;
                                }
                            } catch (Throwable th18) {
                                th = th18;
                                z = false;
                            }
                        } catch (Throwable th19) {
                            th = th19;
                            r1 = str4;
                            z2 = z2;
                        }
                    } catch (Throwable th20) {
                        th = th20;
                        strArr = strArr7;
                        z = false;
                        r1 = 0;
                        z13 = false;
                        z2 = z2;
                    }
                } else {
                    z2 = false;
                    SSLContext.setCipherSuite(jMake, "ALL", false);
                    jNewSSL = SSL.newSSL(jMake, true);
                    ciphers = SSL.getCiphers(jNewSSL);
                    length = ciphers.length;
                    i = 0;
                    while (i < length) {
                        z = z12;
                        str3 = ciphers[i];
                        if (str3 != null) {
                            linkedHashSet6.add(str3);
                        }
                        i++;
                        z12 = z;
                    }
                    z = z12;
                    z7 = IS_BORINGSSL;
                    if (z7) {
                        Collections.addAll(linkedHashSet6, EXTRA_SUPPORTED_TLS_1_3_CIPHERS);
                        Collections.addAll(linkedHashSet6, "AEAD-AES128-GCM-SHA256", "AEAD-AES256-GCM-SHA384", "AEAD-CHACHA20-POLY1305-SHA256");
                    }
                    pemPrivateKeyValueOf = PemPrivateKey.valueOf("-----BEGIN PRIVATE KEY-----\nMIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCCBtayYNDrM3NFnkBbwTd6gaWp\na84ENvkWzWgFGtVAe5iZUChqrAPNdgnQs7Brb3cCBYRDWOlxtnaGmhhDOoRkFMucWEyuFEWUfops\nk0PxjfeRn+JJUEEO4Zt1JslKGUz7hbBD0gCyjgxni9bdLWK/l8YakuBu1dGYF/9FTyiY3QaKOW9a\nUtYdaKMs3zFC3JIW4FDuyxbxFwoBqvLelSbpRRAH4KjqWd+2LRPNqDw+COEAmrZnfBuwZGc/ZhK9\nihorqrOYddFiWn8/GuMEBkCaQsmzhhOb9cUX5+R5jHiL3OodvKid7nJ6tGJuwdpdlYudQv6sWh4x\n0q+vRVLewaaFAgMBAAECggEAP8tPJvFtTxhNJAkCloHz0D0vpDHqQBMgntlkgayqmBqLwhyb18pR\ni0qwgh7HHc7wWqOOQuSqlEnrWRrdcI6TSe8R/sErzfTQNoznKWIPYcI/hskk4sdnQ//Yn9/Jvnsv\nU/BBjOTJxtD+sQbhAl80JcA3R+5sArURQkfzzHOL/YMqzAsn5hTzp7HZCxUqBk3KaHRxV7NefeOE\nxlZuWSmxYWfbFIs4kx19/1t7h8CHQWezw+G60G2VBtSBBxDnhBWvqG6R/wpzJ3nEhPLLY9T+XIHe\nipzdMOOOUZorfIg7M+pyYPji+ZIZxIpY5OjrOzXHciAjRtr5Y7l99K1CG1LguQKBgQDrQfIMxxtZ\nvxU/1cRmUV9l7pt5bjV5R6byXq178LxPKVYNjdZ840Q0/OpZEVqaT1xKVi35ohP1QfNjxPLlHD+K\niDAR9z6zkwjIrbwPCnb5kuXy4lpwPcmmmkva25fI7qlpHtbcuQdoBdCfr/KkKaUCMPyY89LCXgEw\n5KTDj64UywKBgQCNfbO+eZLGzhiHhtNJurresCsIGWlInv322gL8CSfBMYl6eNfUTZvUDdFhPISL\nUljKWzXDrjw0ujFSPR0XhUGtiq89H+HUTuPPYv25gVXO+HTgBFZEPl4PpA+BUsSVZy0NddneyqLk\n42Wey9omY9Q8WsdNQS5cbUvy0uG6WFoX7wKBgQDZ1jpW8pa0x2bZsQsm4vo+3G5CRnZlUp+XlWt2\ndDcp5dC0xD1zbs1dc0NcLeGDOTDv9FSl7hok42iHXXq8AygjEm/QcuwwQ1nC2HxmQP5holAiUs4D\nWHM8PWs3wFYPzE459EBoKTxeaeP/uWAn+he8q7d5uWvSZlEcANs/6e77eQKBgD21Ar0hfFfj7mK8\n9E0FeRZBsqK3omkfnhcYgZC11Xa2SgT1yvs2Va2n0RcdM5kncr3eBZav2GYOhhAdwyBM55XuE/sO\neokDVutNeuZ6d5fqV96TRaRBpvgfTvvRwxZ9hvKF4Vz+9wfn/JvCwANaKmegF6ejs7pvmF3whq2k\ndrZVAoGAX5YxQ5XMTD0QbMAl7/6qp6S58xNoVdfCkmkj1ZLKaHKIjS/benkKGlySVQVPexPfnkZx\np/Vv9yyphBoudiTBS9Uog66ueLYZqpgxlM/6OhYg86Gm3U2ycvMxYjBM1NFiyze21AqAhI+HX+Ot\nmraV2/guSgDgZAhukRZzeQ2RucI=\n-----END PRIVATE KEY-----".getBytes(CharsetUtil.US_ASCII));
                    SSLContext.setCertificateCallback(jMake, (CertificateCallback) null);
                    bio = ReferenceCountedOpenSslContext.toBIO(ByteBufAllocator.DEFAULT, selfSignedCertificate());
                    x509Chain = SSL.parseX509Chain(bio);
                    bio2 = ReferenceCountedOpenSslContext.toBIO(UnpooledByteBufAllocator.DEFAULT, pemPrivateKeyValueOf.retain());
                    privateKey = SSL.parsePrivateKey(bio2, (String) null);
                    SSL.setKeyMaterial(jNewSSL, x509Chain, privateKey);
                    zContains = SystemPropertyUtil.contains("io.netty.handler.ssl.openssl.useKeyManagerFactory");
                    if (z7) {
                        z11 = SystemPropertyUtil.getBoolean("io.netty.handler.ssl.openssl.useKeyManagerFactory", true);
                        if (zContains) {
                            logger.info("System property 'io.netty.handler.ssl.openssl.useKeyManagerFactory' is deprecated and so will be ignored in the future");
                        }
                        z10 = z11;
                        pemPrivateKeyValueOf.release();
                        z13 = true;
                        r1 = z10;
                        SSL.freeSSL(jNewSSL);
                        if (bio != 0) {
                            SSL.freeBIO(bio);
                        }
                        if (bio2 != 0) {
                            SSL.freeBIO(bio2);
                        }
                        if (x509Chain != 0) {
                            SSL.freeX509Chain(x509Chain);
                        }
                        if (privateKey != 0) {
                            SSL.freePrivateKey(privateKey);
                        }
                        str = SystemPropertyUtil.get("jdk.tls.namedGroups", null);
                        if (str != null) {
                            strArrSplit = str.split(",");
                            linkedHashSet3 = new LinkedHashSet(strArrSplit.length);
                            linkedHashSet4 = new LinkedHashSet(strArrSplit.length);
                            linkedHashSet5 = new LinkedHashSet();
                            length2 = strArrSplit.length;
                            while (r13 < length2) {
                                str2 = strArrSplit[r13];
                                openSsl = GroupsConverter.toOpenSsl(str2);
                                String[] strArr16 = strArrSplit;
                                if (SSLContext.setCurvesList(jMake, new String[]{openSsl})) {
                                    linkedHashSet4.add(openSsl);
                                    linkedHashSet3.add(str2);
                                } else {
                                    linkedHashSet5.add(str2);
                                }
                                strArrSplit = strArr16;
                            }
                            if (linkedHashSet3.isEmpty()) {
                                String[] strArr17 = EmptyArrays.EMPTY_STRINGS;
                                strArr2 = (String[]) linkedHashSet7.toArray(strArr17);
                                logger.info("All configured namedGroups are not supported: {}. Use default: {}.", Arrays.toString(linkedHashSet5.toArray(strArr17)), Arrays.toString(DEFAULT_NAMED_GROUPS));
                            } else {
                                strArr3 = EmptyArrays.EMPTY_STRINGS;
                                strArr4 = (String[]) linkedHashSet3.toArray(strArr3);
                                if (linkedHashSet5.isEmpty()) {
                                    logger.info("Using configured namedGroups -D 'jdk.tls.namedGroup': {} ", Arrays.toString(strArr4));
                                } else {
                                    logger.info("Using supported configured namedGroups: {}. Unsupported namedGroups: {}. ", Arrays.toString(strArr4), Arrays.toString(linkedHashSet5.toArray(strArr3)));
                                }
                                strArr2 = (String[]) linkedHashSet4.toArray(strArr3);
                            }
                        } else {
                            strArr2 = (String[]) linkedHashSet7.toArray(EmptyArrays.EMPTY_STRINGS);
                        }
                        SSLContext.free(jMake);
                        r2 = r1;
                        z3 = z2;
                    } else {
                        if (zContains) {
                            logger.info("System property 'io.netty.handler.ssl.openssl.useKeyManagerFactory' is deprecated and will be ignored when using BoringSSL");
                        }
                        z11 = true;
                        z10 = z11;
                        pemPrivateKeyValueOf.release();
                        z13 = true;
                        r1 = z10;
                        SSL.freeSSL(jNewSSL);
                        if (bio != 0) {
                            SSL.freeBIO(bio);
                        }
                        if (bio2 != 0) {
                            SSL.freeBIO(bio2);
                        }
                        if (x509Chain != 0) {
                            SSL.freeX509Chain(x509Chain);
                        }
                        if (privateKey != 0) {
                            SSL.freePrivateKey(privateKey);
                        }
                        str = SystemPropertyUtil.get("jdk.tls.namedGroups", null);
                        if (str != null) {
                            strArrSplit = str.split(",");
                            linkedHashSet3 = new LinkedHashSet(strArrSplit.length);
                            linkedHashSet4 = new LinkedHashSet(strArrSplit.length);
                            linkedHashSet5 = new LinkedHashSet();
                            length2 = strArrSplit.length;
                            while (r13 < length2) {
                                str2 = strArrSplit[r13];
                                openSsl = GroupsConverter.toOpenSsl(str2);
                                String[] strArr18 = strArrSplit;
                                if (SSLContext.setCurvesList(jMake, new String[]{openSsl})) {
                                    linkedHashSet4.add(openSsl);
                                    linkedHashSet3.add(str2);
                                } else {
                                    linkedHashSet5.add(str2);
                                }
                                strArrSplit = strArr18;
                            }
                            if (linkedHashSet3.isEmpty()) {
                                String[] strArr19 = EmptyArrays.EMPTY_STRINGS;
                                strArr2 = (String[]) linkedHashSet7.toArray(strArr19);
                                logger.info("All configured namedGroups are not supported: {}. Use default: {}.", Arrays.toString(linkedHashSet5.toArray(strArr19)), Arrays.toString(DEFAULT_NAMED_GROUPS));
                            } else {
                                strArr3 = EmptyArrays.EMPTY_STRINGS;
                                strArr4 = (String[]) linkedHashSet3.toArray(strArr3);
                                if (linkedHashSet5.isEmpty()) {
                                    logger.info("Using configured namedGroups -D 'jdk.tls.namedGroup': {} ", Arrays.toString(strArr4));
                                } else {
                                    logger.info("Using supported configured namedGroups: {}. Unsupported namedGroups: {}. ", Arrays.toString(strArr4), Arrays.toString(linkedHashSet5.toArray(strArr3)));
                                }
                                strArr2 = (String[]) linkedHashSet4.toArray(strArr3);
                            }
                        } else {
                            strArr2 = (String[]) linkedHashSet7.toArray(EmptyArrays.EMPTY_STRINGS);
                        }
                        SSLContext.free(jMake);
                        r2 = r1;
                        z3 = z2;
                    }
                }
            } catch (Throwable th21) {
                th = th21;
                strArr = strArr7;
                z = false;
                r1 = 0;
                z13 = false;
                z2 = false;
            }
        } catch (Exception e11) {
            e = e11;
            z = false;
            strArr = strArr5;
            r1 = 0;
            z13 = false;
            z2 = false;
        }
        NAMED_GROUPS = strArr2;
        Set<String> setUnmodifiableSet10 = Collections.unmodifiableSet(linkedHashSet6);
        AVAILABLE_OPENSSL_CIPHER_SUITES = setUnmodifiableSet10;
        linkedHashSet = new LinkedHashSet(setUnmodifiableSet10.size() * 2);
        while (r0.hasNext()) {
            if (SslUtils.isTLSv13Cipher(str8)) {
                linkedHashSet.add(CipherSuiteConverter.toJava(str8, "TLS"));
                linkedHashSet.add(CipherSuiteConverter.toJava(str8, ch.qos.logback.core.net.ssl.SSL.DEFAULT_PROTOCOL));
            } else {
                linkedHashSet.add(str8);
            }
        }
        SslUtils.addIfSupported(linkedHashSet, arrayList, SslUtils.DEFAULT_CIPHER_SUITES);
        SslUtils.addIfSupported(linkedHashSet, arrayList, SslUtils.TLSV13_CIPHER_SUITES);
        SslUtils.addIfSupported(linkedHashSet, arrayList, EXTRA_SUPPORTED_TLS_1_3_CIPHERS);
        SslUtils.useFallbackCiphersIfDefaultIsEmpty(arrayList, linkedHashSet);
        listUnmodifiableList = Collections.unmodifiableList(arrayList);
        DEFAULT_CIPHERS = listUnmodifiableList;
        Set<String> setUnmodifiableSet11 = Collections.unmodifiableSet(linkedHashSet);
        AVAILABLE_JAVA_CIPHER_SUITES = setUnmodifiableSet11;
        Set<String> set6 = AVAILABLE_OPENSSL_CIPHER_SUITES;
        LinkedHashSet linkedHashSet12 = new LinkedHashSet(setUnmodifiableSet11.size() + set6.size());
        linkedHashSet12.addAll(set6);
        linkedHashSet12.addAll(setUnmodifiableSet11);
        AVAILABLE_CIPHER_SUITES = linkedHashSet12;
        SUPPORTS_KEYMANAGER_FACTORY = z13;
        USE_KEYMANAGER_FACTORY = r2;
        linkedHashSet2 = new LinkedHashSet(6);
        linkedHashSet2.add(SslProtocols.SSL_v2_HELLO);
        if (doesSupportProtocol(1, SSL.SSL_OP_NO_SSLv2)) {
            linkedHashSet2.add(SslProtocols.SSL_v2);
        }
        if (doesSupportProtocol(2, SSL.SSL_OP_NO_SSLv3)) {
            linkedHashSet2.add(SslProtocols.SSL_v3);
        }
        if (doesSupportProtocol(4, SSL.SSL_OP_NO_TLSv1)) {
            linkedHashSet2.add(SslProtocols.TLS_v1);
        }
        if (doesSupportProtocol(8, SSL.SSL_OP_NO_TLSv1_1)) {
            linkedHashSet2.add(SslProtocols.TLS_v1_1);
        }
        if (doesSupportProtocol(16, SSL.SSL_OP_NO_TLSv1_2)) {
            linkedHashSet2.add(SslProtocols.TLS_v1_2);
        }
        if (z3 || !doesSupportProtocol(32, SSL.SSL_OP_NO_TLSv1_3)) {
            z4 = true;
            TLSV13_SUPPORTED = z;
        } else {
            linkedHashSet2.add(SslProtocols.TLS_v1_3);
            z4 = true;
            TLSV13_SUPPORTED = true;
        }
        setUnmodifiableSet = Collections.unmodifiableSet(linkedHashSet2);
        SUPPORTED_PROTOCOLS_SET = setUnmodifiableSet;
        SUPPORTS_OCSP = doesSupportOcsp();
        internalLogger2 = logger;
        if (internalLogger2.isDebugEnabled()) {
            internalLogger2.debug("Supported protocols (OpenSSL): {} ", setUnmodifiableSet);
            internalLogger2.debug("Default cipher suites (OpenSSL): {}", listUnmodifiableList);
        }
        try {
            X509Certificate.getInstance("-----BEGIN CERTIFICATE-----\nMIICrjCCAZagAwIBAgIIdSvQPv1QAZQwDQYJKoZIhvcNAQELBQAwFjEUMBIGA1UEAxMLZXhhbXBs\nZS5jb20wIBcNMTgwNDA2MjIwNjU5WhgPOTk5OTEyMzEyMzU5NTlaMBYxFDASBgNVBAMTC2V4YW1w\nbGUuY29tMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAggbWsmDQ6zNzRZ5AW8E3eoGl\nqWvOBDb5Fs1oBRrVQHuYmVAoaqwDzXYJ0LOwa293AgWEQ1jpcbZ2hpoYQzqEZBTLnFhMrhRFlH6K\nbJND8Y33kZ/iSVBBDuGbdSbJShlM+4WwQ9IAso4MZ4vW3S1iv5fGGpLgbtXRmBf/RU8omN0Gijlv\nWlLWHWijLN8xQtySFuBQ7ssW8RcKAary3pUm6UUQB+Co6lnfti0Tzag8PgjhAJq2Z3wbsGRnP2YS\nvYoaK6qzmHXRYlp/PxrjBAZAmkLJs4YTm/XFF+fkeYx4i9zqHbyone5yerRibsHaXZWLnUL+rFoe\nMdKvr0VS3sGmhQIDAQABMA0GCSqGSIb3DQEBCwUAA4IBAQADQi441pKmXf9FvUV5EHU4v8nJT9Iq\nyqwsKwXnr7AsUlDGHBD7jGrjAXnG5rGxuNKBQ35wRxJATKrUtyaquFUL6H8O6aGQehiFTk6zmPbe\n12Gu44vqqTgIUxnv3JQJiox8S2hMxsSddpeCmSdvmalvD6WG4NthH6B9ZaBEiep1+0s0RUaBYn73\nI7CCUaAtbjfR6pcJjrFk5ei7uwdQZFSJtkP2z8r7zfeANJddAKFlkaMWn7u+OIVuB4XPooWicObk\nNAHFtP65bocUYnDpTVdiyvn8DdqyZ/EO8n1bBKBzuSLplk2msW4pdgaFgY7Vw/0wzcFXfUXmL1uy\nG8sQD/wx\n-----END CERTIFICATE-----".getBytes(CharsetUtil.US_ASCII));
            z5 = z4;
        } catch (CertificateException unused5) {
            z5 = z;
        }
        JAVAX_CERTIFICATE_CREATION_SUPPORTED = z5;
    }

    private OpenSsl() {
    }

    @Deprecated
    public static Set<String> availableCipherSuites() {
        return availableOpenSslCipherSuites();
    }

    public static Set<String> availableJavaCipherSuites() {
        return AVAILABLE_JAVA_CIPHER_SUITES;
    }

    public static Set<String> availableOpenSslCipherSuites() {
        return AVAILABLE_OPENSSL_CIPHER_SUITES;
    }

    public static String checkTls13Ciphers(InternalLogger internalLogger, String str) {
        boolean z;
        if (IS_BORINGSSL && !str.isEmpty()) {
            String[] strArr = EXTRA_SUPPORTED_TLS_1_3_CIPHERS;
            HashSet hashSet = new HashSet(strArr.length);
            Collections.addAll(hashSet, strArr);
            String[] strArrSplit = str.split(ServerSentEventKt.COLON);
            int length = strArrSplit.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                }
                String str2 = strArrSplit[i];
                if (hashSet.isEmpty() || (!hashSet.remove(str2) && !hashSet.remove(CipherSuiteConverter.toJava(str2, "TLS")))) {
                    z = true;
                    break;
                }
                i++;
            }
            if ((!hashSet.isEmpty()) | z) {
                if (internalLogger.isInfoEnabled()) {
                    StringBuilder sb = new StringBuilder(128);
                    for (String str3 : str.split(ServerSentEventKt.COLON)) {
                        sb.append(CipherSuiteConverter.toJava(str3, "TLS"));
                        sb.append(ServerSentEventKt.COLON);
                    }
                    sb.setLength(sb.length() - 1);
                    internalLogger.info("BoringSSL doesn't allow to enable or disable TLSv1.3 ciphers explicitly. Provided TLSv1.3 ciphers: '{}', default TLSv1.3 ciphers that will be used: '{}'.", sb, EXTRA_SUPPORTED_TLS_1_3_CIPHERS_STRING);
                }
                return EXTRA_SUPPORTED_TLS_1_3_CIPHERS_STRING;
            }
        }
        return str;
    }

    public static String[] defaultProtocols(boolean z) {
        Set<String> set = z ? CLIENT_DEFAULT_PROTOCOLS : SERVER_DEFAULT_PROTOCOLS;
        ArrayList arrayList = new ArrayList(set.size());
        for (String str : set) {
            if (SUPPORTED_PROTOCOLS_SET.contains(str)) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(EmptyArrays.EMPTY_STRINGS);
    }

    private static boolean doesSupportOcsp() throws Throwable {
        long jMake;
        if (version() >= 268443648) {
            try {
                jMake = SSLContext.make(16, 1);
                try {
                    SSLContext.enableOcsp(jMake, false);
                    if (jMake != -1) {
                        SSLContext.free(jMake);
                    }
                    return true;
                } catch (Exception unused) {
                    if (jMake != -1) {
                        SSLContext.free(jMake);
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    if (jMake != -1) {
                        SSLContext.free(jMake);
                    }
                    throw th;
                }
            } catch (Exception unused2) {
                jMake = -1;
            } catch (Throwable th2) {
                th = th2;
                jMake = -1;
            }
        }
        return false;
    }

    private static boolean doesSupportProtocol(int i, int i2) {
        if (i2 == 0) {
            return false;
        }
        try {
            long jMake = SSLContext.make(i, 2);
            if (jMake != -1) {
                SSLContext.free(jMake);
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void ensureAvailability() {
        Throwable th = UNAVAILABILITY_CAUSE;
        if (th != null) {
            throw ((Error) new UnsatisfiedLinkError("failed to load the required native library").initCause(th));
        }
    }

    private static boolean initializeTcNative(String str) throws Exception {
        return Library.initialize("provided", str);
    }

    @Deprecated
    public static boolean isAlpnSupported() {
        return ((long) version()) >= 268443648;
    }

    public static boolean isAvailable() {
        return UNAVAILABILITY_CAUSE == null;
    }

    public static boolean isBoringSSL() {
        return IS_BORINGSSL;
    }

    public static boolean isCipherSuiteAvailable(String str) {
        String openSsl = CipherSuiteConverter.toOpenSsl(str, IS_BORINGSSL);
        if (openSsl != null) {
            str = openSsl;
        }
        return AVAILABLE_OPENSSL_CIPHER_SUITES.contains(str);
    }

    public static boolean isOcspSupported() {
        return SUPPORTS_OCSP;
    }

    public static boolean isOptionSupported(SslContextOption<?> sslContextOption) {
        if (isAvailable()) {
            if (sslContextOption == OpenSslContextOption.USE_TASKS) {
                return true;
            }
            if (isBoringSSL()) {
                return sslContextOption == OpenSslContextOption.ASYNC_PRIVATE_KEY_METHOD || sslContextOption == OpenSslContextOption.PRIVATE_KEY_METHOD || sslContextOption == OpenSslContextOption.CERTIFICATE_COMPRESSION_ALGORITHMS || sslContextOption == OpenSslContextOption.TLS_FALSE_START || sslContextOption == OpenSslContextOption.MAX_CERTIFICATE_LIST_BYTES;
            }
        }
        return false;
    }

    public static boolean isSessionCacheSupported() {
        return ((long) version()) >= 269484032;
    }

    public static boolean isTlsv13Supported() {
        return TLSV13_SUPPORTED;
    }

    private static void loadTcNative() throws Exception {
        String strNormalizedOs = PlatformDependent.normalizedOs();
        String strNormalizedArch = PlatformDependent.normalizedArch();
        LinkedHashSet linkedHashSet = new LinkedHashSet(5);
        if ("linux".equals(strNormalizedOs)) {
            Iterator<String> it = PlatformDependent.normalizedLinuxClassifiers().iterator();
            while (it.hasNext()) {
                linkedHashSet.add("netty_tcnative_" + strNormalizedOs + '_' + strNormalizedArch + "_" + it.next());
            }
            linkedHashSet.add("netty_tcnative_" + strNormalizedOs + '_' + strNormalizedArch);
            linkedHashSet.add("netty_tcnative_" + strNormalizedOs + '_' + strNormalizedArch + "_fedora");
        } else {
            linkedHashSet.add("netty_tcnative_" + strNormalizedOs + '_' + strNormalizedArch);
        }
        linkedHashSet.add("netty_tcnative_" + strNormalizedArch);
        linkedHashSet.add("netty_tcnative");
        NativeLibraryLoader.loadFirstAvailable(PlatformDependent.getClassLoader(SSLContext.class), (String[]) linkedHashSet.toArray(EmptyArrays.EMPTY_STRINGS));
    }

    public static long memoryAddress(ByteBuf byteBuf) {
        return byteBuf.hasMemoryAddress() ? byteBuf.memoryAddress() : Buffer.address(byteBuf.internalNioBuffer(0, byteBuf.readableBytes()));
    }

    public static void releaseIfNeeded(ReferenceCounted referenceCounted) {
        if (referenceCounted.refCnt() > 0) {
            ReferenceCountUtil.safeRelease(referenceCounted);
        }
    }

    public static java.security.cert.X509Certificate selfSignedCertificate() throws java.security.cert.CertificateException {
        return (java.security.cert.X509Certificate) SslContext.X509_CERT_FACTORY.generateCertificate(new ByteArrayInputStream("-----BEGIN CERTIFICATE-----\nMIICrjCCAZagAwIBAgIIdSvQPv1QAZQwDQYJKoZIhvcNAQELBQAwFjEUMBIGA1UEAxMLZXhhbXBs\nZS5jb20wIBcNMTgwNDA2MjIwNjU5WhgPOTk5OTEyMzEyMzU5NTlaMBYxFDASBgNVBAMTC2V4YW1w\nbGUuY29tMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAggbWsmDQ6zNzRZ5AW8E3eoGl\nqWvOBDb5Fs1oBRrVQHuYmVAoaqwDzXYJ0LOwa293AgWEQ1jpcbZ2hpoYQzqEZBTLnFhMrhRFlH6K\nbJND8Y33kZ/iSVBBDuGbdSbJShlM+4WwQ9IAso4MZ4vW3S1iv5fGGpLgbtXRmBf/RU8omN0Gijlv\nWlLWHWijLN8xQtySFuBQ7ssW8RcKAary3pUm6UUQB+Co6lnfti0Tzag8PgjhAJq2Z3wbsGRnP2YS\nvYoaK6qzmHXRYlp/PxrjBAZAmkLJs4YTm/XFF+fkeYx4i9zqHbyone5yerRibsHaXZWLnUL+rFoe\nMdKvr0VS3sGmhQIDAQABMA0GCSqGSIb3DQEBCwUAA4IBAQADQi441pKmXf9FvUV5EHU4v8nJT9Iq\nyqwsKwXnr7AsUlDGHBD7jGrjAXnG5rGxuNKBQ35wRxJATKrUtyaquFUL6H8O6aGQehiFTk6zmPbe\n12Gu44vqqTgIUxnv3JQJiox8S2hMxsSddpeCmSdvmalvD6WG4NthH6B9ZaBEiep1+0s0RUaBYn73\nI7CCUaAtbjfR6pcJjrFk5ei7uwdQZFSJtkP2z8r7zfeANJddAKFlkaMWn7u+OIVuB4XPooWicObk\nNAHFtP65bocUYnDpTVdiyvn8DdqyZ/EO8n1bBKBzuSLplk2msW4pdgaFgY7Vw/0wzcFXfUXmL1uy\nG8sQD/wx\n-----END CERTIFICATE-----".getBytes(CharsetUtil.US_ASCII)));
    }

    @Deprecated
    public static boolean supportsHostnameValidation() {
        return isAvailable();
    }

    public static boolean supportsKeyManagerFactory() {
        return SUPPORTS_KEYMANAGER_FACTORY;
    }

    public static Throwable unavailabilityCause() {
        return UNAVAILABILITY_CAUSE;
    }

    public static boolean useKeyManagerFactory() {
        return USE_KEYMANAGER_FACTORY;
    }

    public static int version() {
        if (isAvailable()) {
            return SSL.version();
        }
        return -1;
    }

    public static String versionString() {
        if (isAvailable()) {
            return SSL.versionString();
        }
        return null;
    }

    private static Set<String> defaultProtocols(String str) {
        String str2 = SystemPropertyUtil.get(str, null);
        HashSet hashSet = new HashSet();
        if (str2 != null) {
            for (String str3 : str2.split(",")) {
                hashSet.add(str3.trim());
            }
            return hashSet;
        }
        hashSet.add(SslProtocols.TLS_v1_2);
        hashSet.add(SslProtocols.TLS_v1_3);
        return hashSet;
    }
}
