package com.appsflyer.internal;

import android.graphics.PointF;
import android.os.Build;
import com.appsflyer.AFLogger;
import defpackage.alk;
import defpackage.d6e;
import defpackage.myh;
import defpackage.sjk;
import defpackage.unh;
import defpackage.vtx;
import defpackage.xvh;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.text.Charsets;
import kotlin.text.MatchGroup;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class AFd1wSDK implements AFd1xSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int AFKeystoreWrapper = 1;
    private static char copy = 10357;
    private static int copydefault = 0;
    private static char equals = 787;
    private static char hashCode = 7956;
    private static char toString = 48673;
    private AFd1zSDK AFAdRevenueData;
    private final xvh areAllFieldsValid;
    private AFd1xSDK.AFa1vSDK component1;
    private final xvh component2;
    private final xvh component3;
    private final String component4;
    private final xvh getCurrencyIso4217Code;
    private final xvh getMediationNetwork;
    private final xvh getMonetizationNetwork;
    private final xvh getRevenue;

    /* JADX INFO: renamed from: com.appsflyer.internal.AFd1wSDK$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/appsflyer/internal/AFd1ySDK;", "AFAdRevenueData", "()Lcom/appsflyer/internal/AFd1ySDK;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class AnonymousClass1 extends unh implements Function0<AFd1ySDK> {
        public AnonymousClass1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: AFAdRevenueData, reason: merged with bridge method [inline-methods] */
        public final AFd1ySDK invoke() {
            AFc1hSDK aFc1hSDKAFInAppEventParameterName = AFd1wSDK.getCurrencyIso4217Code(AFd1wSDK.this).AFInAppEventParameterName();
            aFc1hSDKAFInAppEventParameterName.getClass();
            return new AFd1ySDK(aFc1hSDKAFInAppEventParameterName);
        }
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFd1wSDK$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/appsflyer/internal/AFc1qSDK;", "getCurrencyIso4217Code", "()Lcom/appsflyer/internal/AFc1qSDK;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class AnonymousClass2 extends unh implements Function0<AFc1qSDK> {
        public AnonymousClass2() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: getCurrencyIso4217Code, reason: merged with bridge method [inline-methods] */
        public final AFc1qSDK invoke() {
            AFc1qSDK aFc1qSDKComponent4 = AFd1wSDK.getCurrencyIso4217Code(AFd1wSDK.this).component4();
            aFc1qSDKComponent4.getClass();
            return aFc1qSDKComponent4;
        }
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFd1wSDK$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/appsflyer/internal/AFc1oSDK;", "getCurrencyIso4217Code", "()Lcom/appsflyer/internal/AFc1oSDK;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class AnonymousClass3 extends unh implements Function0<AFc1oSDK> {
        public AnonymousClass3() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: getCurrencyIso4217Code, reason: merged with bridge method [inline-methods] */
        public final AFc1oSDK invoke() {
            AFc1oSDK aFc1oSDKAFAdRevenueData = AFd1wSDK.getCurrencyIso4217Code(AFd1wSDK.this).AFAdRevenueData();
            aFc1oSDKAFAdRevenueData.getClass();
            return aFc1oSDKAFAdRevenueData;
        }
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFd1wSDK$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/appsflyer/internal/AFf1kSDK;", "getRevenue", "()Lcom/appsflyer/internal/AFf1kSDK;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class AnonymousClass4 extends unh implements Function0<AFf1kSDK> {
        public AnonymousClass4() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: getRevenue, reason: merged with bridge method [inline-methods] */
        public final AFf1kSDK invoke() {
            AFf1kSDK aFf1kSDKComponent1 = AFd1wSDK.getCurrencyIso4217Code(AFd1wSDK.this).component1();
            aFf1kSDKComponent1.getClass();
            return aFf1kSDKComponent1;
        }
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFd1wSDK$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ljava/util/concurrent/ExecutorService;", "getMediationNetwork", "()Ljava/util/concurrent/ExecutorService;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class AnonymousClass5 extends unh implements Function0<ExecutorService> {
        public AnonymousClass5() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: getMediationNetwork, reason: merged with bridge method [inline-methods] */
        public final ExecutorService invoke() {
            ExecutorService monetizationNetwork = AFd1wSDK.getCurrencyIso4217Code(AFd1wSDK.this).getMonetizationNetwork();
            monetizationNetwork.getClass();
            return monetizationNetwork;
        }
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFd1wSDK$6, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/appsflyer/internal/AFf1eSDK;", "getRevenue", "()Lcom/appsflyer/internal/AFf1eSDK;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class AnonymousClass6 extends unh implements Function0<AFf1eSDK> {
        public AnonymousClass6() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: getRevenue, reason: merged with bridge method [inline-methods] */
        public final AFf1eSDK invoke() {
            AFf1eSDK aFf1eSDKAFInAppEventType = AFd1wSDK.getCurrencyIso4217Code(AFd1wSDK.this).AFInAppEventType();
            aFf1eSDKAFInAppEventType.getClass();
            return aFf1eSDKAFInAppEventType;
        }
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFd1wSDK$7, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/appsflyer/internal/AFd1vSDK;", "getMediationNetwork", "()Lcom/appsflyer/internal/AFd1vSDK;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class AnonymousClass7 extends unh implements Function0<AFd1vSDK> {
        public AnonymousClass7() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: getMediationNetwork, reason: merged with bridge method [inline-methods] */
        public final AFd1vSDK invoke() {
            return new AFd1vSDK(AFd1wSDK.this.getRevenue());
        }
    }

    public AFd1wSDK(AFd1zSDK aFd1zSDK) {
        aFd1zSDK.getClass();
        this.AFAdRevenueData = aFd1zSDK;
        this.getRevenue = myh.b(new AnonymousClass4());
        this.getMediationNetwork = myh.b(new AnonymousClass3());
        this.getMonetizationNetwork = myh.b(new AnonymousClass2());
        this.getCurrencyIso4217Code = myh.b(new AnonymousClass6());
        this.component2 = myh.b(new AnonymousClass5());
        this.component4 = "6.17.5";
        this.component3 = myh.b(new AnonymousClass1());
        this.areAllFieldsValid = myh.b(new AnonymousClass7());
    }

    private final boolean AFAdRevenueData(AFh1aSDK aFh1aSDK) {
        AFKeystoreWrapper = (copydefault + 29) % 128;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long monetizationNetwork = ((AFc1qSDK) getMediationNetwork(new Object[]{this}, 1891172040, -1891172038, System.identityHashCode(this))).getMonetizationNetwork("af_send_exc_to_server_window", -1L);
        if (aFh1aSDK.getMonetizationNetwork >= jCurrentTimeMillis / 1000 && monetizationNetwork != -1) {
            AFKeystoreWrapper = (copydefault + 123) % 128;
            if (monetizationNetwork >= jCurrentTimeMillis) {
                return getMonetizationNetwork(aFh1aSDK);
            }
        }
        return false;
    }

    private static void a(String str, int i, Object[] objArr) {
        char[] charArray;
        if (str != null) {
            $11 = ($10 + 51) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        AFk1qSDK aFk1qSDK = new AFk1qSDK();
        char[] cArr2 = new char[cArr.length];
        aFk1qSDK.getRevenue = 0;
        char[] cArr3 = new char[2];
        while (true) {
            int i2 = aFk1qSDK.getRevenue;
            if (i2 >= cArr.length) {
                break;
            }
            cArr3[0] = cArr[i2];
            cArr3[1] = cArr[i2 + 1];
            int i3 = 58224;
            for (int i4 = 0; i4 < 16; i4++) {
                char c = cArr3[1];
                char c2 = cArr3[0];
                char c3 = (char) (c - (((c2 + i3) ^ ((c2 << 4) + ((char) (((long) toString) ^ (-1199070254561146252L))))) ^ ((c2 >>> 5) + ((char) (((long) copy) ^ (-1199070254561146252L))))));
                cArr3[1] = c3;
                cArr3[0] = (char) (c2 - (((c3 >>> 5) + ((char) (((long) hashCode) ^ (-1199070254561146252L)))) ^ ((c3 + i3) ^ ((c3 << 4) + ((char) (((long) equals) ^ (-1199070254561146252L)))))));
                i3 -= 40503;
            }
            int i5 = aFk1qSDK.getRevenue;
            cArr2[i5] = cArr3[0];
            cArr2[i5 + 1] = cArr3[1];
            aFk1qSDK.getRevenue = i5 + 2;
        }
        String str2 = new String(cArr2, 0, i);
        int i6 = $10 + 97;
        $11 = i6 % 128;
        if (i6 % 2 != 0) {
            objArr[0] = str2;
        } else {
            int i7 = 2 / 0;
            objArr[0] = str2;
        }
    }

    private final ExecutorService areAllFieldsValid() {
        copydefault = (AFKeystoreWrapper + 53) % 128;
        ExecutorService executorService = (ExecutorService) this.component2.getValue();
        AFKeystoreWrapper = (copydefault + 119) % 128;
        return executorService;
    }

    private final AFf1eSDK component1() {
        AFKeystoreWrapper = (copydefault + 109) % 128;
        AFf1eSDK aFf1eSDK = (AFf1eSDK) this.getCurrencyIso4217Code.getValue();
        copydefault = (AFKeystoreWrapper + 117) % 128;
        return aFf1eSDK;
    }

    private final AFc1qSDK component2() {
        return (AFc1qSDK) getMediationNetwork(new Object[]{this}, 1891172040, -1891172038, System.identityHashCode(this));
    }

    private AFd1uSDK component3() {
        copydefault = (AFKeystoreWrapper + 75) % 128;
        AFd1uSDK aFd1uSDK = (AFd1uSDK) this.areAllFieldsValid.getValue();
        int i = copydefault + 77;
        AFKeystoreWrapper = i % 128;
        if (i % 2 == 0) {
            int i2 = 15 / 0;
        }
        return aFd1uSDK;
    }

    private final AFh1aSDK component4() {
        return (AFh1aSDK) getMediationNetwork(new Object[]{this}, -2108652204, 2108652208, System.identityHashCode(this));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003b, code lost:
    
        if (getMediationNetwork(r0) == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003d, code lost:
    
        com.appsflyer.internal.AFd1wSDK.copydefault = (com.appsflyer.internal.AFd1wSDK.AFKeystoreWrapper + 121) % 128;
        r1 = component1().getMediationNetwork();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004d, code lost:
    
        if (r1 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004f, code lost:
    
        r0 = new org.json.JSONObject(getMonetizationNetwork(getRevenue(r0), getRevenue().getRevenue())).toString();
        r0.getClass();
        getMediationNetwork(new java.lang.Object[]{r9, r0, r1}, -1856843688, 1856843689, java.lang.System.identityHashCode(r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x007c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x007d, code lost:
    
        com.appsflyer.internal.AFh1ySDK.v$default(com.appsflyer.AFLogger.INSTANCE, com.appsflyer.internal.AFg1cSDK.AFKeystoreWrapper, "skipping", false, 4, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0089, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x008a, code lost:
    
        r9 = com.appsflyer.internal.AFd1wSDK.AFKeystoreWrapper + 3;
        com.appsflyer.internal.AFd1wSDK.copydefault = r9 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0094, code lost:
    
        if ((r9 % 2) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0096, code lost:
    
        r9 = 18 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x009a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0024, code lost:
    
        if (r0 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0035, code lost:
    
        if (r0 != null) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void copy() {
        /*
            r9 = this;
            int r0 = com.appsflyer.internal.AFd1wSDK.copydefault
            int r0 = r0 + 15
            int r1 = r0 % 128
            com.appsflyer.internal.AFd1wSDK.AFKeystoreWrapper = r1
            int r0 = r0 % 2
            r1 = 2108652208(0x7daf7ab0, float:2.915649E37)
            r2 = -2108652204(0xffffffff82508554, float:-1.531969E-37)
            if (r0 != 0) goto L27
            java.lang.Object[] r0 = new java.lang.Object[]{r9}
            int r3 = java.lang.System.identityHashCode(r9)
            java.lang.Object r0 = getMediationNetwork(r0, r2, r1, r3)
            com.appsflyer.internal.AFh1aSDK r0 = (com.appsflyer.internal.AFh1aSDK) r0
            r1 = 33
            int r1 = r1 / 0
            if (r0 == 0) goto L8a
            goto L37
        L27:
            java.lang.Object[] r0 = new java.lang.Object[]{r9}
            int r3 = java.lang.System.identityHashCode(r9)
            java.lang.Object r0 = getMediationNetwork(r0, r2, r1, r3)
            com.appsflyer.internal.AFh1aSDK r0 = (com.appsflyer.internal.AFh1aSDK) r0
            if (r0 == 0) goto L8a
        L37:
            boolean r1 = r9.getMediationNetwork(r0)
            if (r1 == 0) goto L7d
            int r1 = com.appsflyer.internal.AFd1wSDK.AFKeystoreWrapper
            int r1 = r1 + 121
            int r1 = r1 % 128
            com.appsflyer.internal.AFd1wSDK.copydefault = r1
            com.appsflyer.internal.AFf1eSDK r1 = r9.component1()
            java.lang.String r1 = r1.getMediationNetwork()
            if (r1 == 0) goto L9a
            java.util.Map r0 = r9.getRevenue(r0)
            com.appsflyer.internal.AFc1cSDK r2 = r9.getRevenue()
            java.util.List r2 = r2.getRevenue()
            java.util.Map r0 = getMonetizationNetwork(r0, r2)
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>(r0)
            java.lang.String r0 = r2.toString()
            r0.getClass()
            java.lang.Object[] r0 = new java.lang.Object[]{r9, r0, r1}
            int r9 = java.lang.System.identityHashCode(r9)
            r1 = -1856843688(0xffffffff9152d058, float:-1.663028E-28)
            r2 = 1856843689(0x6ead2fa9, float:2.6799262E28)
            getMediationNetwork(r0, r1, r2, r9)
            return
        L7d:
            com.appsflyer.AFLogger r3 = com.appsflyer.AFLogger.INSTANCE
            com.appsflyer.internal.AFg1cSDK r4 = com.appsflyer.internal.AFg1cSDK.EXCEPTION_MANAGER
            r7 = 4
            r8 = 0
            java.lang.String r5 = "skipping"
            r6 = 0
            com.appsflyer.internal.AFh1ySDK.v$default(r3, r4, r5, r6, r7, r8)
            return
        L8a:
            int r9 = com.appsflyer.internal.AFd1wSDK.AFKeystoreWrapper
            int r9 = r9 + 3
            int r0 = r9 % 128
            com.appsflyer.internal.AFd1wSDK.copydefault = r0
            int r9 = r9 % 2
            if (r9 == 0) goto L9a
            r9 = 18
            int r9 = r9 / 0
        L9a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1wSDK.copy():void");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:67:0x0134 A[Catch: all -> 0x0022, TRY_ENTER, TryCatch #1 {all -> 0x0022, blocks: (B:3:0x0001, B:5:0x001f, B:9:0x0027, B:11:0x0038, B:14:0x0060, B:16:0x0071, B:18:0x0078, B:20:0x008b, B:22:0x008f, B:24:0x009c, B:26:0x00a4, B:28:0x00aa, B:30:0x00b8, B:32:0x00be, B:34:0x00ca, B:36:0x00d0, B:38:0x00d6, B:40:0x00e1, B:45:0x00eb, B:47:0x00f4, B:49:0x00fa, B:51:0x0100, B:53:0x0106, B:55:0x0109, B:57:0x010f, B:59:0x011f, B:67:0x0134, B:69:0x013a, B:71:0x014a, B:73:0x014e, B:75:0x0159, B:76:0x015e, B:85:0x016f, B:92:0x01ee, B:94:0x01f2, B:96:0x0202, B:97:0x0206, B:87:0x0187, B:89:0x01a1, B:90:0x01b9, B:82:0x0167, B:79:0x0163, B:91:0x01d4, B:63:0x012e, B:77:0x0161, B:42:0x00e6), top: B:105:0x0001, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0139  */
    /* JADX WARN: Code duplicated, block: B:86:0x0185 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0187 A[Catch: all -> 0x0022, TryCatch #1 {all -> 0x0022, blocks: (B:3:0x0001, B:5:0x001f, B:9:0x0027, B:11:0x0038, B:14:0x0060, B:16:0x0071, B:18:0x0078, B:20:0x008b, B:22:0x008f, B:24:0x009c, B:26:0x00a4, B:28:0x00aa, B:30:0x00b8, B:32:0x00be, B:34:0x00ca, B:36:0x00d0, B:38:0x00d6, B:40:0x00e1, B:45:0x00eb, B:47:0x00f4, B:49:0x00fa, B:51:0x0100, B:53:0x0106, B:55:0x0109, B:57:0x010f, B:59:0x011f, B:67:0x0134, B:69:0x013a, B:71:0x014a, B:73:0x014e, B:75:0x0159, B:76:0x015e, B:85:0x016f, B:92:0x01ee, B:94:0x01f2, B:96:0x0202, B:97:0x0206, B:87:0x0187, B:89:0x01a1, B:90:0x01b9, B:82:0x0167, B:79:0x0163, B:91:0x01d4, B:63:0x012e, B:77:0x0161, B:42:0x00e6), top: B:105:0x0001, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x019f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x01a1 A[Catch: all -> 0x0022, TryCatch #1 {all -> 0x0022, blocks: (B:3:0x0001, B:5:0x001f, B:9:0x0027, B:11:0x0038, B:14:0x0060, B:16:0x0071, B:18:0x0078, B:20:0x008b, B:22:0x008f, B:24:0x009c, B:26:0x00a4, B:28:0x00aa, B:30:0x00b8, B:32:0x00be, B:34:0x00ca, B:36:0x00d0, B:38:0x00d6, B:40:0x00e1, B:45:0x00eb, B:47:0x00f4, B:49:0x00fa, B:51:0x0100, B:53:0x0106, B:55:0x0109, B:57:0x010f, B:59:0x011f, B:67:0x0134, B:69:0x013a, B:71:0x014a, B:73:0x014e, B:75:0x0159, B:76:0x015e, B:85:0x016f, B:92:0x01ee, B:94:0x01f2, B:96:0x0202, B:97:0x0206, B:87:0x0187, B:89:0x01a1, B:90:0x01b9, B:82:0x0167, B:79:0x0163, B:91:0x01d4, B:63:0x012e, B:77:0x0161, B:42:0x00e6), top: B:105:0x0001, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01b9 A[Catch: all -> 0x0022, TryCatch #1 {all -> 0x0022, blocks: (B:3:0x0001, B:5:0x001f, B:9:0x0027, B:11:0x0038, B:14:0x0060, B:16:0x0071, B:18:0x0078, B:20:0x008b, B:22:0x008f, B:24:0x009c, B:26:0x00a4, B:28:0x00aa, B:30:0x00b8, B:32:0x00be, B:34:0x00ca, B:36:0x00d0, B:38:0x00d6, B:40:0x00e1, B:45:0x00eb, B:47:0x00f4, B:49:0x00fa, B:51:0x0100, B:53:0x0106, B:55:0x0109, B:57:0x010f, B:59:0x011f, B:67:0x0134, B:69:0x013a, B:71:0x014a, B:73:0x014e, B:75:0x0159, B:76:0x015e, B:85:0x016f, B:92:0x01ee, B:94:0x01f2, B:96:0x0202, B:97:0x0206, B:87:0x0187, B:89:0x01a1, B:90:0x01b9, B:82:0x0167, B:79:0x0163, B:91:0x01d4, B:63:0x012e, B:77:0x0161, B:42:0x00e6), top: B:105:0x0001, inners: #0 }] */
    private final synchronized void copydefault() {
        Integer numValueOf;
        Pair<Integer, Integer> monetizationNetwork;
        String str;
        String str2;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        String strA;
        Integer intOrNull;
        String strA2;
        Integer intOrNull2;
        String strA3;
        try {
            copydefault = (AFKeystoreWrapper + 13) % 128;
            AFh1aSDK aFh1aSDK = (AFh1aSDK) getMediationNetwork(new Object[]{this}, -2108652204, 2108652208, System.identityHashCode(this));
            if ((aFh1aSDK != null ? aFh1aSDK.getMonetizationNetwork : -1L) < System.currentTimeMillis() / 1000) {
                AFh1ySDK.v$default(AFLogger.INSTANCE, AFg1cSDK.EXCEPTION_MANAGER, "TTL is already passed", false, 4, null);
                ((AFc1qSDK) getMediationNetwork(new Object[]{this}, 1891172040, -1891172038, System.identityHashCode(this))).AFAdRevenueData("af_send_exc_to_server_window");
                getRevenue().getCurrencyIso4217Code();
                return;
            }
            AFh1aSDK aFh1aSDK2 = (AFh1aSDK) getMediationNetwork(new Object[]{this}, -2108652204, 2108652208, System.identityHashCode(this));
            if (aFh1aSDK2 == null || !getMonetizationNetwork(aFh1aSDK2)) {
                ((AFc1qSDK) getMediationNetwork(new Object[]{this}, 1891172040, -1891172038, System.identityHashCode(this))).AFAdRevenueData("af_send_exc_to_server_window");
                getRevenue().getCurrencyIso4217Code();
            } else {
                AFh1aSDK aFh1aSDK3 = (AFh1aSDK) getMediationNetwork(new Object[]{this}, -2108652204, 2108652208, System.identityHashCode(this));
                Pair<Integer, Integer> pairAFAdRevenueData = null;
                try {
                    if (aFh1aSDK3 == null || (str2 = aFh1aSDK3.getRevenue) == null) {
                        numValueOf = null;
                    } else {
                        alk alkVarE = new Regex("(\\d+).(\\d+).(\\d+).*").e(str2);
                        if (alkVarE != null) {
                            MatchGroup matchGroupF = alkVarE.c.f(1);
                            if (matchGroupF == null || (strA3 = matchGroupF.getA()) == null) {
                                iIntValue2 = 0;
                            } else {
                                copydefault = (AFKeystoreWrapper + 109) % 128;
                                Integer intOrNull3 = StringsKt.toIntOrNull(strA3);
                                if (intOrNull3 != null) {
                                    iIntValue2 = intOrNull3.intValue();
                                } else {
                                    iIntValue2 = 0;
                                }
                            }
                            int i = iIntValue2 * 1000000;
                            MatchGroup matchGroupF2 = alkVarE.c.f(2);
                            if (matchGroupF2 == null || (strA2 = matchGroupF2.getA()) == null || (intOrNull2 = StringsKt.toIntOrNull(strA2)) == null) {
                                iIntValue3 = 0;
                            } else {
                                int i2 = copydefault + 123;
                                AFKeystoreWrapper = i2 % 128;
                                if (i2 % 2 == 0) {
                                    throw null;
                                }
                                iIntValue3 = intOrNull2.intValue();
                            }
                            int i3 = (iIntValue3 * 1000) + i;
                            MatchGroup matchGroupF3 = alkVarE.c.f(3);
                            iIntValue = i3 + ((matchGroupF3 == null || (strA = matchGroupF3.getA()) == null || (intOrNull = StringsKt.toIntOrNull(strA)) == null) ? 0 : intOrNull.intValue());
                        } else {
                            iIntValue = -1;
                        }
                        numValueOf = Integer.valueOf(iIntValue);
                    }
                    AFh1aSDK aFh1aSDK4 = (AFh1aSDK) getMediationNetwork(new Object[]{this}, -2108652204, 2108652208, System.identityHashCode(this));
                    if (aFh1aSDK4 != null) {
                        int i4 = copydefault + 15;
                        AFKeystoreWrapper = i4 % 128;
                        int i5 = i4 % 2;
                        String str3 = aFh1aSDK4.getRevenue;
                        if (i5 == 0) {
                            int i6 = 29 / 0;
                            if (str3 != null) {
                                monetizationNetwork = AFd1rSDK.getMonetizationNetwork(str3);
                            } else {
                                monetizationNetwork = null;
                            }
                        } else if (str3 != null) {
                            monetizationNetwork = AFd1rSDK.getMonetizationNetwork(str3);
                        } else {
                            monetizationNetwork = null;
                        }
                    } else {
                        monetizationNetwork = null;
                    }
                    AFh1aSDK aFh1aSDK5 = (AFh1aSDK) getMediationNetwork(new Object[]{this}, -2108652204, 2108652208, System.identityHashCode(this));
                    if (aFh1aSDK5 != null && (str = aFh1aSDK5.getRevenue) != null) {
                        int i7 = AFKeystoreWrapper + 99;
                        copydefault = i7 % 128;
                        if (i7 % 2 != 0) {
                            AFd1rSDK.AFAdRevenueData(str);
                            throw null;
                        }
                        pairAFAdRevenueData = AFd1rSDK.AFAdRevenueData(str);
                    }
                    if (numValueOf != null && numValueOf.intValue() == -1) {
                        if (monetizationNetwork != null) {
                            getRevenue().getCurrencyIso4217Code(((Number) monetizationNetwork.b).intValue(), ((Number) monetizationNetwork.c).intValue());
                        } else if (pairAFAdRevenueData != null) {
                            getRevenue().getCurrencyIso4217Code(((Number) pairAFAdRevenueData.b).intValue(), ((Number) pairAFAdRevenueData.c).intValue());
                        } else {
                            ((AFc1qSDK) getMediationNetwork(new Object[]{this}, 1891172040, -1891172038, System.identityHashCode(this))).AFAdRevenueData("af_send_exc_to_server_window");
                            getRevenue().getCurrencyIso4217Code();
                        }
                    } else if (monetizationNetwork == null) {
                        AFKeystoreWrapper = (copydefault + 59) % 128;
                        getRevenue().getMonetizationNetwork(this.component4);
                    } else if (monetizationNetwork != null) {
                        getRevenue().getCurrencyIso4217Code(((Number) monetizationNetwork.b).intValue(), ((Number) monetizationNetwork.c).intValue());
                    } else if (pairAFAdRevenueData != null) {
                        getRevenue().getCurrencyIso4217Code(((Number) pairAFAdRevenueData.b).intValue(), ((Number) pairAFAdRevenueData.c).intValue());
                    } else {
                        ((AFc1qSDK) getMediationNetwork(new Object[]{this}, 1891172040, -1891172038, System.identityHashCode(this))).AFAdRevenueData("af_send_exc_to_server_window");
                        getRevenue().getCurrencyIso4217Code();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            AFd1xSDK.AFa1vSDK aFa1vSDK = this.component1;
            if (aFa1vSDK != null) {
                AFh1aSDK aFh1aSDK6 = (AFh1aSDK) getMediationNetwork(new Object[]{this}, -2108652204, 2108652208, System.identityHashCode(this));
                aFa1vSDK.onConfigurationChanged(aFh1aSDK6 != null ? AFAdRevenueData(aFh1aSDK6) : false);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private final synchronized void equals() {
        boolean zAFAdRevenueData;
        try {
            copydefault = (AFKeystoreWrapper + 119) % 128;
            AFh1aSDK aFh1aSDK = (AFh1aSDK) getMediationNetwork(new Object[]{this}, -2108652204, 2108652208, System.identityHashCode(this));
            if (aFh1aSDK != null) {
                if (aFh1aSDK.getMediationNetwork == -1) {
                    ((AFc1qSDK) getMediationNetwork(new Object[]{this}, 1891172040, -1891172038, System.identityHashCode(this))).AFAdRevenueData("af_send_exc_to_server_window");
                } else if (((AFc1qSDK) getMediationNetwork(new Object[]{this}, 1891172040, -1891172038, System.identityHashCode(this))).getMonetizationNetwork("af_send_exc_to_server_window", -1L) == -1) {
                    AFKeystoreWrapper = (copydefault + 21) % 128;
                    getCurrencyIso4217Code(aFh1aSDK);
                }
                zAFAdRevenueData = AFAdRevenueData(aFh1aSDK);
            } else {
                zAFAdRevenueData = false;
            }
            AFd1xSDK.AFa1vSDK aFa1vSDK = this.component1;
            if (aFa1vSDK != null) {
                aFa1vSDK.onConfigurationChanged(zAFAdRevenueData);
                int i = AFKeystoreWrapper + 111;
                copydefault = i % 128;
                if (i % 2 == 0) {
                } else {
                    throw null;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCurrencyIso4217Code(AFd1wSDK aFd1wSDK, Throwable th, String str) {
        aFd1wSDK.getClass();
        th.getClass();
        str.getClass();
        AFh1aSDK aFh1aSDK = (AFh1aSDK) getMediationNetwork(new Object[]{aFd1wSDK}, -2108652204, 2108652208, System.identityHashCode(aFd1wSDK));
        if (aFh1aSDK != null) {
            int i = copydefault + 99;
            AFKeystoreWrapper = i % 128;
            if (i % 2 != 0 ? !aFd1wSDK.AFAdRevenueData(aFh1aSDK) : aFd1wSDK.AFAdRevenueData(aFh1aSDK)) {
                AFKeystoreWrapper = (copydefault + 49) % 128;
            } else {
                AFKeystoreWrapper = (copydefault + 91) % 128;
                aFd1wSDK.getRevenue().AFAdRevenueData(th, str);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x005e, code lost:
    
        if (r12 == (-1)) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0062, code lost:
    
        if (r12 >= r10) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0065, code lost:
    
        r1 = ((com.appsflyer.internal.AFc1qSDK) getMediationNetwork(new java.lang.Object[]{r16}, 1891172040, -1891172038, java.lang.System.identityHashCode(r16))).getRevenue("af_send_exc_min", -1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x007a, code lost:
    
        if (r1 == (-1)) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x007c, code lost:
    
        r2 = com.appsflyer.internal.AFd1wSDK.AFKeystoreWrapper + 31;
        com.appsflyer.internal.AFd1wSDK.copydefault = r2 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0086, code lost:
    
        if ((r2 % 2) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0088, code lost:
    
        r3 = 95 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0093, code lost:
    
        if (getRevenue().getMediationNetwork() >= r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x009e, code lost:
    
        if (getRevenue().getMediationNetwork() >= r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a5, code lost:
    
        return getMonetizationNetwork(r17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a6, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a7, code lost:
    
        r0 = com.appsflyer.internal.AFd1wSDK.copydefault + 63;
        com.appsflyer.internal.AFd1wSDK.AFKeystoreWrapper = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b1, code lost:
    
        if ((r0 % 2) == 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b3, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b5, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x003a, code lost:
    
        if (r17.getMonetizationNetwork < (r10 / 1000)) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0059, code lost:
    
        if (r17.getMonetizationNetwork < (r10 / 1000)) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x005b, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean getMediationNetwork(com.appsflyer.internal.AFh1aSDK r17) {
        /*
            r16 = this;
            r0 = r17
            int r1 = com.appsflyer.internal.AFd1wSDK.copydefault
            int r1 = r1 + 19
            int r2 = r1 % 128
            com.appsflyer.internal.AFd1wSDK.AFKeystoreWrapper = r2
            int r1 = r1 % 2
            r2 = 1000(0x3e8, double:4.94E-321)
            java.lang.String r4 = "af_send_exc_to_server_window"
            r5 = -1
            r7 = -1891172038(0xffffffff8f47013a, float:-9.811694E-30)
            r8 = 1891172040(0x70b8fec8, float:4.5802603E29)
            r9 = 0
            if (r1 != 0) goto L3d
            long r10 = java.lang.System.currentTimeMillis()
            java.lang.Object[] r1 = new java.lang.Object[]{r16}
            int r12 = java.lang.System.identityHashCode(r16)
            java.lang.Object r1 = getMediationNetwork(r1, r8, r7, r12)
            com.appsflyer.internal.AFc1qSDK r1 = (com.appsflyer.internal.AFc1qSDK) r1
            long r12 = r1.getMonetizationNetwork(r4, r5)
            long r14 = r0.getMonetizationNetwork
            long r1 = r10 / r2
            int r1 = (r14 > r1 ? 1 : (r14 == r1 ? 0 : -1))
            r2 = 9
            int r2 = r2 / r9
            if (r1 >= 0) goto L5c
            goto L5b
        L3d:
            long r10 = java.lang.System.currentTimeMillis()
            java.lang.Object[] r1 = new java.lang.Object[]{r16}
            int r12 = java.lang.System.identityHashCode(r16)
            java.lang.Object r1 = getMediationNetwork(r1, r8, r7, r12)
            com.appsflyer.internal.AFc1qSDK r1 = (com.appsflyer.internal.AFc1qSDK) r1
            long r12 = r1.getMonetizationNetwork(r4, r5)
            long r14 = r0.getMonetizationNetwork
            long r1 = r10 / r2
            int r1 = (r14 > r1 ? 1 : (r14 == r1 ? 0 : -1))
            if (r1 >= 0) goto L5c
        L5b:
            return r9
        L5c:
            int r1 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r1 == 0) goto La7
            int r1 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r1 >= 0) goto L65
            goto La7
        L65:
            java.lang.Object[] r1 = new java.lang.Object[]{r16}
            int r2 = java.lang.System.identityHashCode(r16)
            java.lang.Object r1 = getMediationNetwork(r1, r8, r7, r2)
            com.appsflyer.internal.AFc1qSDK r1 = (com.appsflyer.internal.AFc1qSDK) r1
            java.lang.String r2 = "af_send_exc_min"
            r3 = -1
            int r1 = r1.getRevenue(r2, r3)
            if (r1 == r3) goto La6
            int r2 = com.appsflyer.internal.AFd1wSDK.AFKeystoreWrapper
            int r2 = r2 + 31
            int r3 = r2 % 128
            com.appsflyer.internal.AFd1wSDK.copydefault = r3
            int r2 = r2 % 2
            if (r2 == 0) goto L96
            com.appsflyer.internal.AFc1cSDK r2 = r16.getRevenue()
            int r2 = r2.getMediationNetwork()
            r3 = 95
            int r3 = r3 / r9
            if (r2 >= r1) goto La1
            goto La6
        L96:
            com.appsflyer.internal.AFc1cSDK r2 = r16.getRevenue()
            int r2 = r2.getMediationNetwork()
            if (r2 >= r1) goto La1
            goto La6
        La1:
            boolean r0 = r16.getMonetizationNetwork(r17)
            return r0
        La6:
            return r9
        La7:
            int r0 = com.appsflyer.internal.AFd1wSDK.copydefault
            int r0 = r0 + 63
            int r1 = r0 % 128
            com.appsflyer.internal.AFd1wSDK.AFKeystoreWrapper = r1
            int r0 = r0 % 2
            if (r0 == 0) goto Lb4
            return r9
        Lb4:
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1wSDK.getMediationNetwork(com.appsflyer.internal.AFh1aSDK):boolean");
    }

    private static /* synthetic */ Object getMonetizationNetwork(Object[] objArr) {
        AFd1wSDK aFd1wSDK = (AFd1wSDK) objArr[0];
        int i = AFKeystoreWrapper + 77;
        copydefault = i % 128;
        byte b = 2;
        if (i % 2 == 0) {
            aFd1wSDK.areAllFieldsValid().execute(new i(aFd1wSDK, b));
            return null;
        }
        aFd1wSDK.areAllFieldsValid().execute(new i(aFd1wSDK, b));
        int i2 = 69 / 0;
        return null;
    }

    private final Map<String, String> getRevenue(AFh1aSDK aFh1aSDK) {
        Object[] objArr = new Object[1];
        a("炜桪ꪴ鐅⠖ᰫ", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 5, objArr);
        Map<String, String> mapE = sjk.e(new Pair(((String) objArr[0]).intern(), Build.BRAND), new Pair("model", Build.MODEL), new Pair("app_id", getMediationNetwork().getCurrencyIso4217Code.getMonetizationNetwork.getPackageName()), new Pair("p_ex", new AFa1uSDK().AFAdRevenueData()), new Pair("api", String.valueOf(Build.VERSION.SDK_INT)), new Pair("sdk", this.component4), new Pair("uid", AFb1kSDK.getCurrencyIso4217Code(getMediationNetwork().getMediationNetwork)), new Pair("exc_config", aFh1aSDK.AFAdRevenueData()));
        int i = AFKeystoreWrapper + 111;
        copydefault = i % 128;
        if (i % 2 == 0) {
            return mapE;
        }
        throw null;
    }

    @Override // com.appsflyer.internal.AFd1xSDK
    public final void getMonetizationNetwork(AFd1xSDK.AFa1vSDK aFa1vSDK) {
        int i = AFKeystoreWrapper + 31;
        copydefault = i % 128;
        if (i % 2 == 0) {
            this.component1 = aFa1vSDK;
            areAllFieldsValid().execute(new i(this, (byte) 0));
        } else {
            this.component1 = aFa1vSDK;
            areAllFieldsValid().execute(new i(this, (byte) 0));
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMonetizationNetwork(AFd1wSDK aFd1wSDK) {
        int i = copydefault + 13;
        AFKeystoreWrapper = i % 128;
        if (i % 2 != 0) {
            aFd1wSDK.getClass();
            aFd1wSDK.copydefault();
        } else {
            aFd1wSDK.getClass();
            aFd1wSDK.copydefault();
            throw null;
        }
    }

    private static Map<String, Object> getMonetizationNetwork(Map<String, ? extends Object> map, List<AFc1aSDK> list) {
        AFKeystoreWrapper = (copydefault + 121) % 128;
        Map<String, Object> mapE = sjk.e(new Pair("deviceInfo", map), new Pair("excs", AFd1qSDK.getMediationNetwork(list)));
        copydefault = (AFKeystoreWrapper + 15) % 128;
        return mapE;
    }

    private final boolean getMonetizationNetwork(AFh1aSDK aFh1aSDK) {
        new AFd1pSDK();
        String str = this.component4;
        String str2 = aFh1aSDK.getRevenue;
        str2.getClass();
        boolean currencyIso4217Code = AFd1pSDK.getCurrencyIso4217Code(str, str2);
        int i = copydefault + 97;
        AFKeystoreWrapper = i % 128;
        if (i % 2 == 0) {
            int i2 = 79 / 0;
        }
        return currencyIso4217Code;
    }

    @Override // com.appsflyer.internal.AFd1xSDK
    public final void getMonetizationNetwork() {
        getMediationNetwork(new Object[]{this}, 452613973, -452613973, System.identityHashCode(this));
    }

    @Override // com.appsflyer.internal.AFd1xSDK
    public final void getMonetizationNetwork(Throwable th, String str) {
        getMediationNetwork(new Object[]{this, th, str}, -1045855402, 1045855405, System.identityHashCode(this));
    }

    @Override // com.appsflyer.internal.AFd1xSDK
    public final void AFAdRevenueData() {
        int i = AFKeystoreWrapper + 97;
        copydefault = i % 128;
        if (i % 2 != 0) {
            areAllFieldsValid().execute(new i(this, (byte) 1));
            int i2 = 82 / 0;
        } else {
            areAllFieldsValid().execute(new i(this, (byte) 1));
        }
        copydefault = (AFKeystoreWrapper + 119) % 128;
    }

    private static /* synthetic */ Object AFAdRevenueData(Object[] objArr) {
        AFi1zSDK aFi1zSDK;
        AFd1wSDK aFd1wSDK = (AFd1wSDK) objArr[0];
        AFKeystoreWrapper = (copydefault + 77) % 128;
        AFi1vSDK aFi1vSDK = aFd1wSDK.getCurrencyIso4217Code().AFAdRevenueData.getCurrencyIso4217Code;
        if (aFi1vSDK == null || (aFi1zSDK = aFi1vSDK.getMonetizationNetwork) == null) {
            return null;
        }
        int i = AFKeystoreWrapper + 109;
        copydefault = i % 128;
        if (i % 2 == 0) {
            return aFi1zSDK.getCurrencyIso4217Code;
        }
        AFh1aSDK aFh1aSDK = aFi1zSDK.getCurrencyIso4217Code;
        throw null;
    }

    public static final /* synthetic */ AFd1zSDK getCurrencyIso4217Code(AFd1wSDK aFd1wSDK) {
        int i = copydefault + 101;
        AFKeystoreWrapper = i % 128;
        int i2 = i % 2;
        AFd1zSDK aFd1zSDK = aFd1wSDK.AFAdRevenueData;
        if (i2 != 0) {
            return aFd1zSDK;
        }
        throw null;
    }

    private final AFf1kSDK getCurrencyIso4217Code() {
        copydefault = (AFKeystoreWrapper + 1) % 128;
        AFf1kSDK aFf1kSDK = (AFf1kSDK) this.getRevenue.getValue();
        int i = AFKeystoreWrapper + 1;
        copydefault = i % 128;
        if (i % 2 == 0) {
            return aFf1kSDK;
        }
        throw null;
    }

    private final void getCurrencyIso4217Code(AFh1aSDK aFh1aSDK) {
        copydefault = (AFKeystoreWrapper + 97) % 128;
        int i = aFh1aSDK.getCurrencyIso4217Code;
        long millis = TimeUnit.DAYS.toMillis(aFh1aSDK.getMediationNetwork) + System.currentTimeMillis();
        AFc1qSDK aFc1qSDK = (AFc1qSDK) getMediationNetwork(new Object[]{this}, 1891172040, -1891172038, System.identityHashCode(this));
        aFc1qSDK.AFAdRevenueData("af_send_exc_to_server_window", millis);
        aFc1qSDK.getMediationNetwork("af_send_exc_min", i);
        int i2 = AFKeystoreWrapper + 17;
        copydefault = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static Object getCurrencyIso4217Code(Object[] objArr) {
        AFd1wSDK aFd1wSDK = (AFd1wSDK) objArr[0];
        String str = (String) objArr[1];
        String str2 = (String) objArr[2];
        copydefault = (AFKeystoreWrapper + 61) % 128;
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        aFd1wSDK.component3().getMonetizationNetwork(bytes, d6e.w("Authorization", AFj1dSDK.getMonetizationNetwork(str, str2)), 2000);
        int i = AFKeystoreWrapper + 69;
        copydefault = i % 128;
        if (i % 2 != 0) {
            int i2 = 36 / 0;
        }
        return null;
    }

    public final AFc1cSDK getRevenue() {
        copydefault = (AFKeystoreWrapper + 93) % 128;
        AFc1cSDK aFc1cSDK = (AFc1cSDK) this.component3.getValue();
        int i = copydefault + 121;
        AFKeystoreWrapper = i % 128;
        if (i % 2 == 0) {
            int i2 = 3 / 0;
        }
        return aFc1cSDK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getRevenue(AFd1wSDK aFd1wSDK) {
        int i = AFKeystoreWrapper + 61;
        copydefault = i % 128;
        if (i % 2 == 0) {
            aFd1wSDK.getClass();
            aFd1wSDK.equals();
            copydefault = (AFKeystoreWrapper + 99) % 128;
        } else {
            aFd1wSDK.getClass();
            aFd1wSDK.equals();
            throw null;
        }
    }

    private static /* synthetic */ Object getRevenue(Object[] objArr) {
        AFd1wSDK aFd1wSDK = (AFd1wSDK) objArr[0];
        int i = copydefault + 25;
        AFKeystoreWrapper = i % 128;
        int i2 = i % 2;
        AFc1qSDK aFc1qSDK = (AFc1qSDK) aFd1wSDK.getMonetizationNetwork.getValue();
        if (i2 == 0) {
            int i3 = 60 / 0;
        }
        AFKeystoreWrapper = (copydefault + 51) % 128;
        return aFc1qSDK;
    }

    private final AFc1oSDK getMediationNetwork() {
        copydefault = (AFKeystoreWrapper + 9) % 128;
        AFc1oSDK aFc1oSDK = (AFc1oSDK) this.getMediationNetwork.getValue();
        copydefault = (AFKeystoreWrapper + 21) % 128;
        return aFc1oSDK;
    }

    private static /* synthetic */ Object getMediationNetwork(Object[] objArr) {
        AFd1wSDK aFd1wSDK = (AFd1wSDK) objArr[0];
        Throwable th = (Throwable) objArr[1];
        String str = (String) objArr[2];
        AFKeystoreWrapper = (copydefault + 49) % 128;
        th.getClass();
        str.getClass();
        aFd1wSDK.areAllFieldsValid().execute(new vtx(aFd1wSDK, th, str, (byte) 5));
        int i = copydefault + 41;
        AFKeystoreWrapper = i % 128;
        if (i % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMediationNetwork(AFd1wSDK aFd1wSDK) {
        AFKeystoreWrapper = (copydefault + 83) % 128;
        aFd1wSDK.getClass();
        aFd1wSDK.copy();
        AFKeystoreWrapper = (copydefault + 45) % 128;
    }

    public static /* synthetic */ Object getMediationNetwork(Object[] objArr, int i, int i2, int i3) {
        int i4 = ~((~i) | (~i2));
        int i5 = ~i3;
        int i6 = ((i | i2 | i3) * 220) + (((~(i5 | i2)) | i) * (-440)) + ((i4 | (~(i5 | i | i2))) * 220) + (i2 * (-219)) + (i * 221);
        if (i6 == 1) {
            return getCurrencyIso4217Code(objArr);
        }
        if (i6 == 2) {
            return getRevenue(objArr);
        }
        if (i6 != 3) {
            return i6 != 4 ? getMonetizationNetwork(objArr) : AFAdRevenueData(objArr);
        }
        return getMediationNetwork(objArr);
    }

    private final void getMediationNetwork(String str, String str2) {
        getMediationNetwork(new Object[]{this, str, str2}, -1856843688, 1856843689, System.identityHashCode(this));
    }
}
