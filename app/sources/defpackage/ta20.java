package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.KeyEvent;
import androidx.compose.foundation.b;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.content.FileProvider;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.community.feed.community.CommunityFeedConfiguration;
import com.alltrails.alltrails.community.feed.community.PagedCommunityFeedFragment;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.util.date.GMTDateParser;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.math.RoundingMode;
import java.net.URI;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.a;
import kotlin.text.c;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ta20 {
    public static volatile Handler c;
    public static final gh5 k;
    public static final gh5 l;
    public static final gh5 m;
    public static final gh5 n;
    public static final gh5 o;
    public static final gh5 p;
    public static final gh5 q;
    public static final gh5 r;
    public static final gh5 s;
    public static final gh5 t;
    public static final gh5 u;
    public static final StackTraceElement[] v;
    public static final w5u w;
    public static final lq50 x;
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', GMTDateParser.DAY_OF_MONTH, 'e', 'f'};
    public static final char[] b = new char[64];
    public static final int[] d = {1, 2, 3, 6};
    public static final int[] e = {48000, 44100, 32000};
    public static final int[] f = {24000, 22050, 16000};
    public static final int[] g = {2, 1, 2, 3, 3, 4, 4, 5};
    public static final int[] h = {32, 40, 48, 56, 64, 80, 96, SyslogConstants.LOG_ALERT, 128, SyslogConstants.LOG_LOCAL4, 192, 224, 256, 320, 384, 448, 512, 576, 640};
    public static final int[] i = {69, 87, SyslogConstants.LOG_AUDIT, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};
    public static final gh5 j = new gh5(false, -2080856854, new rh5(11));

    static {
        byte b2 = 12;
        k = new gh5(false, 1521424447, new yh5(b2));
        byte b3 = HttpConstants.CR;
        l = new gh5(false, -417114850, new yh5(b3));
        m = new gh5(false, -109003507, new yh5((byte) 14));
        n = new gh5(false, -1041644057, new yh5((byte) 15));
        o = new gh5(false, 1314783942, new yh5((byte) 16));
        p = new gh5(false, -82874528, new yh5((byte) 17));
        q = new gh5(false, 1142650214, new yh5((byte) 18));
        r = new gh5(false, -795889083, new yh5((byte) 19));
        s = new gh5(false, -1650194635, new gi5((byte) 21));
        t = new gh5(false, 1054539136, new ji5((byte) 0));
        u = new gh5(false, -979060080, new qi5(b3));
        v = new StackTraceElement[0];
        w = new w5u(b2);
        x = new lq50((byte) 7);
    }

    public static final CommunityFeedConfiguration A(PagedCommunityFeedFragment pagedCommunityFeedFragment) {
        Bundle arguments = pagedCommunityFeedFragment.getArguments();
        CommunityFeedConfiguration communityFeedConfiguration = arguments != null ? (CommunityFeedConfiguration) arguments.getParcelable("CommunityFeedConfigurationKey") : null;
        if (communityFeedConfiguration == null) {
            communityFeedConfiguration = null;
        }
        if (communityFeedConfiguration != null) {
            return communityFeedConfiguration;
        }
        k530.f("configuration not provided");
        return null;
    }

    public static int B(int i2, int i3) {
        RoundingMode roundingMode = RoundingMode.CEILING;
        roundingMode.getClass();
        if (i3 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i4 = i2 / i3;
        int i5 = i2 - (i3 * i4);
        if (i5 == 0) {
            return i4;
        }
        int i6 = ((i2 ^ i3) >> 31) | 1;
        switch (jug.a[roundingMode.ordinal()]) {
            case 1:
                a3j.v(i5 == 0);
                return i4;
            case 2:
                return i4;
            case 3:
                if (i6 >= 0) {
                    return i4;
                }
                break;
            case 4:
                break;
            case 5:
                if (i6 <= 0) {
                    return i4;
                }
                break;
            case 6:
            case 7:
            case 8:
                int iAbs = Math.abs(i5);
                int iAbs2 = iAbs - (Math.abs(i3) - iAbs);
                if (iAbs2 == 0) {
                    RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                    RoundingMode roundingMode3 = RoundingMode.HALF_EVEN;
                    return i4;
                }
                if (iAbs2 <= 0) {
                    return i4;
                }
                break;
            default:
                throw new AssertionError();
        }
        return i4 + i6;
    }

    public static final String C(String str) {
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        return X(bytes);
    }

    public static int D(int i2, int i3) {
        int i4 = i3 / 2;
        if (i2 < 0 || i2 >= 3 || i3 < 0 || i4 >= 19) {
            return -1;
        }
        int i5 = e[i2];
        if (i5 == 44100) {
            return ((i3 % 2) + i[i4]) * 2;
        }
        int i6 = h[i4];
        return i5 == 32000 ? i6 * 6 : i6 * 4;
    }

    public static int E(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (NullPointerException unused) {
                return bitmap.getRowBytes() * bitmap.getHeight();
            }
        }
        StringBuilder sb = new StringBuilder("Cannot obtain size for recycled Bitmap: ");
        sb.append(bitmap);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap.Config config = bitmap.getConfig();
        sb.append("[");
        sb.append(width);
        sb.append("x");
        sb.append(height);
        sb.append("] ");
        sb.append(config);
        throw new IllegalStateException(sb.toString());
    }

    public static int F(Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i2 = ra20.a[config.ordinal()];
        int i3 = 1;
        if (i2 != 1) {
            i3 = 2;
            if (i2 != 2 && i2 != 3) {
                return i2 != 4 ? 4 : 8;
            }
        }
        return i3;
    }

    public static final long G(KeyEvent keyEvent) {
        return cd2.p(keyEvent.getKeyCode());
    }

    public static final Map H(URI uri) {
        List listSplit$default;
        String query = uri.getQuery();
        if (query == null || (listSplit$default = StringsKt__StringsKt.split$default(query, new String[]{"&"}, false, 0, 6, null)) == null) {
            aaa aaaVar = aaa.b;
            aaaVar.getClass();
            return aaaVar;
        }
        List list = listSplit$default;
        ArrayList<List> arrayList = new ArrayList(jz4.q(10, list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt__StringsKt.split$default((String) it.next(), new String[]{"="}, false, 0, 6, null));
        }
        int iA = rjk.a(jz4.q(10, arrayList));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (List list2 : arrayList) {
            String str = (String) CollectionsKt.firstOrNull(list2);
            String str2 = (String) CollectionsKt.f0(list2);
            linkedHashMap.put(str, str2 != null ? c.q(str2, Marker.ANY_NON_NULL_MARKER, ServerSentEventKt.SPACE, false) : null);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap2;
    }

    public static final int I(bgb bgbVar, Function1 function1) {
        bgbVar.getClass();
        return J(bgbVar, function1).b.size();
    }

    public static final tfg J(bgb bgbVar, Function1 function1) {
        zfb zfbVar;
        tfg tfgVar;
        bgbVar.getClass();
        function1.getClass();
        agb agbVarV = v(bgbVar);
        return (agbVarV == null || (zfbVar = agbVarV.a) == null || (tfgVar = (tfg) function1.invoke(zfbVar)) == null) ? isg.H(new x8k[0]) : tfgVar;
    }

    public static ArrayList K(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (Object obj : collection) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final int L(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action != 1 ? 0 : 1;
        }
        return 2;
    }

    public static Handler M() {
        if (c == null) {
            synchronized (ta20.class) {
                try {
                    if (c == null) {
                        c = new Handler(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00d1 A[Catch: Exception -> 0x0072, TRY_ENTER, TryCatch #8 {Exception -> 0x0072, blocks: (B:6:0x002d, B:11:0x006b, B:35:0x00dc, B:37:0x00e1, B:38:0x00e4, B:30:0x00d1, B:32:0x00d6), top: B:56:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00d6 A[Catch: Exception -> 0x0072, TryCatch #8 {Exception -> 0x0072, blocks: (B:6:0x002d, B:11:0x006b, B:35:0x00dc, B:37:0x00e1, B:38:0x00e4, B:30:0x00d1, B:32:0x00d6), top: B:56:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00dc A[Catch: Exception -> 0x0072, TryCatch #8 {Exception -> 0x0072, blocks: (B:6:0x002d, B:11:0x006b, B:35:0x00dc, B:37:0x00e1, B:38:0x00e4, B:30:0x00d1, B:32:0x00d6), top: B:56:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00e1 A[Catch: Exception -> 0x0072, TryCatch #8 {Exception -> 0x0072, blocks: (B:6:0x002d, B:11:0x006b, B:35:0x00dc, B:37:0x00e1, B:38:0x00e4, B:30:0x00d1, B:32:0x00d6), top: B:56:0x002d }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v7 */
    public static final Uri N(Context context, File file) throws Throwable {
        File externalCacheDir;
        FileOutputStream fileOutputStream;
        Exception e2;
        context.getClass();
        file.getClass();
        String str = context.getPackageName() + ".cropper.fileprovider";
        try {
            Log.i("AIC", "Try get URI for scope storage - content://");
            Uri uriC = FileProvider.c(context, str, file);
            uriC.getClass();
            return uriC;
        } catch (Exception e3) {
            try {
                Log.e("AIC", String.valueOf(e3.getMessage()));
                Log.w("AIC", "ANR Risk -- Copying the file the location cache to avoid 'external-files-path' bug for N+ devices");
                File file2 = new File(context.getCacheDir(), "CROP_LIB_CACHE");
                ?? name = file.getName();
                File file3 = new File(file2, (String) name);
                ?? r3 = 0;
                boolean z = false;
                try {
                    try {
                        name = new FileInputStream(file);
                        try {
                            fileOutputStream = new FileOutputStream(file3);
                            try {
                                jq6.u(name, fileOutputStream);
                                Log.i("AIC", "Completed Android N+ file copy. Attempting to return the cached file");
                                Uri uriC2 = FileProvider.c(context, str, file3);
                                uriC2.getClass();
                                name.close();
                                fileOutputStream.close();
                                return uriC2;
                            } catch (Exception e4) {
                                e2 = e4;
                                Log.e("AIC", String.valueOf(e2.getMessage()));
                                Log.i("AIC", "Trying to provide URI manually");
                                String str2 = "content://" + str + "/files/my_images/";
                                Files.createDirectories(Paths.get(str2, new String[0]), new FileAttribute[0]);
                                Uri uri = Uri.parse(str2 + file.getName());
                                uri.getClass();
                                if (name != 0) {
                                    name.close();
                                }
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                                return uri;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            fileOutputStream = null;
                            name = name;
                            e2 = e;
                            Log.e("AIC", String.valueOf(e2.getMessage()));
                            Log.i("AIC", "Trying to provide URI manually");
                            String str3 = "content://" + str + "/files/my_images/";
                            Files.createDirectories(Paths.get(str3, new String[0]), new FileAttribute[0]);
                            Uri uri2 = Uri.parse(str3 + file.getName());
                            uri2.getClass();
                            if (name != 0) {
                                name.close();
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            return uri2;
                        } catch (Throwable th) {
                            th = th;
                            r3 = name;
                            if (r3 != 0) {
                                r3.close();
                            }
                            if (r3 != 0) {
                                (z ? 1 : 0).close();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception e6) {
                    e = e6;
                    name = 0;
                    fileOutputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    if (r3 != 0) {
                        r3.close();
                    }
                    if (r3 != 0) {
                        (z ? 1 : 0).close();
                    }
                    throw th;
                }
            } catch (Exception e7) {
                Log.e("AIC", String.valueOf(e7.getMessage()));
                if (Build.VERSION.SDK_INT < 29 && (externalCacheDir = context.getExternalCacheDir()) != null) {
                    try {
                        Log.i("AIC", "Use External storage, do not work for OS 29 and above");
                        Uri uriFromFile = Uri.fromFile(new File(externalCacheDir.getPath(), file.getAbsolutePath()));
                        uriFromFile.getClass();
                        return uriFromFile;
                    } catch (Exception e8) {
                        Log.e("AIC", String.valueOf(e8.getMessage()));
                        Log.i("AIC", "Try get URI using file://");
                        Uri uriFromFile2 = Uri.fromFile(file);
                        uriFromFile2.getClass();
                        return uriFromFile2;
                    }
                }
                Log.i("AIC", "Try get URI using file://");
                Uri uriFromFile3 = Uri.fromFile(file);
                uriFromFile3.getClass();
                return uriFromFile3;
            }
        }
    }

    public static int O(int i2, int i3) {
        return (i3 * 31) + i2;
    }

    public static int P(int i2, Object obj) {
        return O(obj == null ? 0 : obj.hashCode(), i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [fct] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    public static final byte[] Q(String str) {
        byte[] fctVar;
        str.getClass();
        try {
            ect ectVar = gct.c;
            if (str.length() % 2 != 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            int length = str.length() / 2;
            fctVar = new byte[length];
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = i2 * 2;
                fctVar[i2] = (byte) (a.a(str.charAt(i3 + 1)) | (a.a(str.charAt(i3)) << 4));
            }
            byte[] bArr = new byte[0];
            ect ectVar2 = gct.c;
            boolean z = fctVar instanceof fct;
            ?? r2 = fctVar;
            if (z) {
                r2 = bArr;
            }
            return (byte[]) r2;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
    }

    public static final boolean R(KeyEvent keyEvent) {
        return keyEvent.isCtrlPressed();
    }

    public static final boolean S(u0i u0iVar, int i2) {
        return i2 <= u0iVar.e() && u0iVar.c() <= i2;
    }

    public static boolean T(int i2, int i3) {
        if (i2 > 0 || i2 == Integer.MIN_VALUE) {
            return i3 > 0 || i3 == Integer.MIN_VALUE;
        }
        return false;
    }

    public static int U(int i2) {
        RoundingMode roundingMode = RoundingMode.UNNECESSARY;
        if (i2 <= 0) {
            k530.l(d6e.h(i2, "x (", ") must be > 0"));
            return 0;
        }
        switch (jug.a[roundingMode.ordinal()]) {
            case 1:
                a3j.v((i2 > 0) & (((i2 + (-1)) & i2) == 0));
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 32 - Integer.numberOfLeadingZeros(i2 - 1);
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i2);
                return (31 - iNumberOfLeadingZeros) + ((~(~(((-1257966797) >>> iNumberOfLeadingZeros) - i2))) >>> 31);
            default:
                throw new AssertionError();
        }
        return 31 - Integer.numberOfLeadingZeros(i2);
    }

    public static final int V(final double d2, List list) {
        int i2;
        list.getClass();
        Function1 function1 = new Function1() { // from class: yj9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                xj9 xj9Var = (xj9) obj;
                xj9Var.getClass();
                return Integer.valueOf(-Double.compare(d2, xj9Var.a()));
            }
        };
        int size = list.size();
        list.getClass();
        iz4.n(list.size(), size);
        int i3 = size - 1;
        int i4 = 0;
        while (true) {
            if (i4 > i3) {
                i2 = -(i4 + 1);
                break;
            }
            i2 = (i4 + i3) >>> 1;
            int iIntValue = ((Number) function1.invoke(list.get(i2))).intValue();
            if (iIntValue >= 0) {
                if (iIntValue <= 0) {
                    break;
                }
                i3 = i2 - 1;
            } else {
                i4 = i2 + 1;
            }
        }
        if (i2 >= 0) {
            return i2;
        }
        int i5 = -i2;
        int i6 = i5 - 1;
        int i7 = i5 - 2;
        if (i6 > list.size() - 1) {
            return list.size() - 1;
        }
        if (i7 < 0) {
            return 0;
        }
        return Math.abs(((xj9) list.get(i7)).a() - d2) <= Math.abs(((xj9) list.get(i6)).a() - d2) ? i7 : i6;
    }

    public static final String W(byte[] bArr) {
        bArr.getClass();
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b2 : bArr) {
            String string = Integer.toString(b2 & 255, CharsKt.checkRadix(16));
            string.getClass();
            sb.append(StringsKt.X(string, 2, '0'));
        }
        return sb.toString();
    }

    public static final String X(byte[] bArr) {
        bArr.getClass();
        byte[] bArr2 = new byte[bArr.length * 2];
        int i2 = 0;
        for (byte b2 : bArr) {
            int i3 = b2 & 255;
            if (i3 < 128) {
                bArr2[i2] = (byte) i3;
                i2++;
            } else {
                int i4 = i2 + 1;
                bArr2[i2] = (byte) ((i3 >> 6) | 192);
                i2 += 2;
                bArr2[i4] = (byte) ((b2 & 63) | 128);
            }
        }
        return new String(Arrays.copyOf(bArr2, i2), Charsets.UTF_8);
    }

    public static evd Y(ckl cklVar) {
        cklVar.getClass();
        String strB = cklVar.b();
        strB.getClass();
        return new evd(new fvd(strB, evd.c.a, cklVar));
    }

    public static int Z(int i2) {
        return (i2 == 0 || i2 == 3) ? 1 : 2;
    }

    public static final void a(final boolean z, final boolean z2, final boolean z3, final i1r i1rVar, final Function0 function0, final Function0 function1, final Function0 function2, final Function1 function3, rk5 rk5Var, final int i2) {
        function0.getClass();
        function1.getClass();
        function3.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1856190247);
        int i3 = i2 | (wceVar.i(z) ? 32 : 16) | (wceVar.i(z2) ? 256 : 128) | (wceVar.i(z3) ? 2048 : 1024) | (wceVar.f(i1rVar == null ? -1 : i1rVar.ordinal()) ? 16384 : 8192) | (wceVar.j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.j(function1) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.j(function2) ? 8388608 : 4194304) | (wceVar.j(function3) ? 67108864 : 33554432);
        if (wceVar.t0(i3 & 1, (38347923 & i3) != 38347922)) {
            Object objO0 = wceVar.o0();
            byte b2 = 6;
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new z9(b2);
                wceVar.R0(objO0);
            }
            ipa ipaVarA = bpa.p(1, (Function1) objO0).a(bpa.e(null, null, 15));
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new z9(b2);
                wceVar.R0(objO1);
            }
            w1b w1bVarA = bpa.t(1, (Function1) objO1).a(bpa.l(null, null, 15));
            ka3 ka3Var = jy9.j;
            fk3 fk3Var = fk3.a;
            l7l l7lVar = l7l.b;
            int i4 = i3 >> 3;
            j740.g(z, fk3Var.a(l7lVar, ka3Var), ipaVarA, w1bVarA, null, szr.K(-1586900047, wceVar, new tl(z2, function0)), wceVar, (i4 & 14) | 200064, 16);
            tsi.h(z3, function1, ut3.J0(fk3Var.a(l7lVar, ka3Var), 0.0f, 0.0f, 0.0f, 36.0f, 7), false, i1rVar, function2, null, function3, wceVar, ((i3 >> 9) & 14) | ((i3 >> 15) & SyslogConstants.LOG_ALERT) | (i3 & 57344) | (458752 & (i3 >> 6)) | (i4 & 29360128), 72);
            wceVar = wceVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(z, z2, z3, i1rVar, function0, function1, function2, function3, i2) { // from class: ul
                public final /* synthetic */ boolean b;
                public final /* synthetic */ boolean c;
                public final /* synthetic */ boolean d;
                public final /* synthetic */ i1r e;
                public final /* synthetic */ Function0 f;
                public final /* synthetic */ Function0 g;
                public final /* synthetic */ Function0 h;
                public final /* synthetic */ Function1 i;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(7);
                    ta20.a(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static int a0(byte[] bArr, int i2, int i3) {
        int iB0 = b0(i2, bArr);
        if (i3 == 0 || i3 == 3) {
            return iB0;
        }
        while (true) {
            int length = bArr.length;
            if (iB0 >= length - 1) {
                return length;
            }
            int i4 = iB0 + 1;
            if ((iB0 - i2) % 2 == 0 && bArr[i4] == 0) {
                return iB0;
            }
            iB0 = b0(i4, bArr);
        }
    }

    /* JADX WARN: Code duplicated, block: B:128:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:129:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:131:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:132:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:135:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:138:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:142:0x0304  */
    /* JADX WARN: Code duplicated, block: B:143:0x0306  */
    /* JADX WARN: Code duplicated, block: B:146:0x030d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:147:0x030f  */
    /* JADX WARN: Code duplicated, block: B:150:0x032f  */
    /* JADX WARN: Code duplicated, block: B:152:0x0344  */
    /* JADX WARN: Code duplicated, block: B:154:0x0361  */
    /* JADX WARN: Code duplicated, block: B:155:0x0366  */
    /* JADX WARN: Code duplicated, block: B:158:0x036e  */
    /* JADX WARN: Code duplicated, block: B:160:0x037b  */
    /* JADX WARN: Code duplicated, block: B:162:0x0383  */
    /* JADX WARN: Code duplicated, block: B:163:0x0385  */
    /* JADX WARN: Code duplicated, block: B:167:0x0393  */
    /* JADX WARN: Code duplicated, block: B:171:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:175:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:176:0x0400  */
    /* JADX WARN: Code duplicated, block: B:179:0x0424  */
    /* JADX WARN: Code duplicated, block: B:180:0x0426  */
    /* JADX WARN: Code duplicated, block: B:186:0x0433  */
    public static final void b(boolean z, wy1 wy1Var, rs1 rs1Var, jph jphVar, os1 os1Var, float f2, Function1 function1, Function1 function2, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        float f3;
        boolean z2;
        int i4;
        int i5;
        pk5 pk5Var;
        pk5 pk5Var2;
        boolean z3;
        Object objO0;
        pk5 pk5Var3;
        boolean z4;
        Object objO1;
        pk5 pk5Var4;
        boolean z5;
        Function0 function0;
        qs1 cta;
        bpy bpyVar;
        qs1 cta2;
        boolean z6;
        boolean zJ;
        Object objO2;
        byte b2;
        Object objO3;
        qa0 qa0Var;
        boolean z7;
        boolean z8;
        Object objO4;
        Function1 function3 = function1;
        os1Var.getClass();
        function3.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-864893404);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.i(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? wceVar.h(wy1Var) : wceVar.j(wy1Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.f(rs1Var == null ? -1 : rs1Var.ordinal()) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? wceVar.h(jphVar) : wceVar.j(jphVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.h(os1Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar.e(f2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            i3 |= wceVar.j(function3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= wceVar.j(function2) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= wceVar.h(o7lVar) ? 67108864 : 33554432;
        }
        int i6 = i3;
        if (wceVar.t0(i6 & 1, (i6 & 38347923) != 38347922)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            ka3 ka3Var = jy9.c;
            mok mokVarC = rj3.c(ka3Var, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar, qa0Var2);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            l7l l7lVar = l7l.b;
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var2);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            u8o.l(os1Var, wceVar, (i6 >> 12) & 14);
            pk5 pk5Var5 = qk5.a;
            if (z) {
                wceVar.F0(-58690684);
                jy9 jy9Var = jy9.r;
                bpy bpyVar2 = new bpy(R.string.landmark_lens_unlock_access_button);
                i4 = 3670016;
                bpy bpyVar3 = new bpy(R.string.landmark_lens_unlock_access_button);
                boolean z9 = (i6 & 3670016) == 1048576;
                Object objO5 = wceVar.o0();
                if (z9 || objO5 == pk5Var5) {
                    objO5 = new q0(function3, (byte) 7);
                    wceVar.R0(objO5);
                }
                Function0 function4 = (Function0) objO5;
                z2 = false;
                jy9Var.E(bpyVar2, bpyVar3, function4, null, null, false, false, null, null, 0, 0, wceVar, 0, 4088);
                wceVar.w(false);
            } else {
                z2 = false;
                i4 = 3670016;
                wceVar.F0(-58362022);
                wceVar.w(false);
            }
            mok mokVarC2 = rj3.c(ka3Var, z2);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC2, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var2);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            boolean z10 = wy1Var instanceof vy1;
            fk3 fk3Var = fk3.a;
            if (z10) {
                wceVar.F0(329971038);
                i5 = ByteChannelKt.CHANNEL_MAX_SIZE;
                keh.f(wy1Var, fk3Var.a(ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, y29.H, 7), jy9.j), null, null, szr.K(-1946819390, wceVar, new zt1(function3, (byte) 0)), wceVar, 24576 | ((i6 >> 3) & 14), 12);
                wceVar.w(false);
            } else {
                i5 = ByteChannelKt.CHANNEL_MAX_SIZE;
                wceVar.F0(330680256);
                wceVar.w(false);
            }
            uy1 uy1Var = r2 instanceof uy1 ? (uy1) wy1Var : null;
            int i7 = i6 & i4;
            boolean z11 = i7 == i5;
            Object objO6 = wceVar.o0();
            if (z11) {
                pk5Var = pk5Var5;
            } else {
                pk5Var = pk5Var5;
                if (objO6 == pk5Var) {
                }
                pk5Var2 = pk5Var;
                zi3.a(uy1Var, null, (Function0) objO6, null, function2, wceVar, 57344 & (i6 >> 9));
                wceVar.w(true);
                if (jphVar == null) {
                    wceVar.F0(-57175188);
                    z5 = false;
                    wceVar.w(false);
                    pk5Var4 = pk5Var2;
                } else {
                    wceVar.F0(-57175187);
                    o7l o7lVarH0 = ut3.H0(r17, y29.G, 0.0f, 2);
                    if (i7 == i5) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objO0 = wceVar.o0();
                    if (z3) {
                        pk5Var3 = pk5Var2;
                    } else {
                        pk5Var3 = pk5Var2;
                        if (objO0 == pk5Var3) {
                        }
                        Function0 function5 = (Function0) objO0;
                        if (i7 == i5) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        objO1 = wceVar.o0();
                        if (z4 || objO1 == pk5Var3) {
                            objO1 = new q0(function3, (byte) 10);
                            wceVar.R0(objO1);
                        }
                        pk5Var4 = pk5Var3;
                        fos.p(jphVar, o7lVarH0, function5, (Function0) objO1, wceVar, 0);
                        wceVar = wceVar;
                        Unit unit = Unit.a;
                        z5 = false;
                        wceVar.w(false);
                    }
                    objO0 = new q0(function3, (byte) 9);
                    wceVar.R0(objO0);
                    Function0 function6 = (Function0) objO0;
                    if (i7 == i5) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objO1 = wceVar.o0();
                    if (z4) {
                        objO1 = new q0(function3, (byte) 10);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new q0(function3, (byte) 10);
                        wceVar.R0(objO1);
                    }
                    pk5Var4 = pk5Var3;
                    fos.p(jphVar, o7lVarH0, function6, (Function0) objO1, wceVar, 0);
                    wceVar = wceVar;
                    Unit unit2 = Unit.a;
                    z5 = false;
                    wceVar.w(false);
                }
                if (rs1Var == null) {
                    wceVar.F0(-56751666);
                    wceVar.w(z5);
                    qa0Var = qa0Var2;
                    z7 = z5;
                } else {
                    wceVar.F0(-56751665);
                    e3o e3oVar = e3o.u;
                    cpy message = rs1Var.getMessage();
                    x8g icon = rs1Var.getIcon();
                    function0 = null;
                    c39 c39Var = c39.INDEFINITE;
                    cta = rs1Var.getCta();
                    if (cta != null) {
                        bpyVar = cta.a;
                    } else {
                        bpyVar = null;
                    }
                    cta2 = rs1Var.getCta();
                    if (cta2 == null) {
                        wceVar.F0(1412083844);
                    } else {
                        wceVar.F0(1412083845);
                        if (i7 == i5) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        zJ = z6 | wceVar.j(cta2);
                        objO2 = wceVar.o0();
                        if (zJ || objO2 == pk5Var4) {
                            objO2 = new q0(function3, cta2);
                            wceVar.R0(objO2);
                        }
                        function0 = (Function0) objO2;
                    }
                    b2 = 0;
                    wceVar.w(false);
                    Function0 function7 = function0;
                    objO3 = wceVar.o0();
                    if (objO3 == pk5Var4) {
                        objO3 = new au1(b2);
                        wceVar.R0(objO3);
                    }
                    Function0 function8 = (Function0) objO3;
                    qa0Var = qa0Var2;
                    e3oVar.f(message, function8, null, c39Var, icon, null, bpyVar, null, null, function7, null, false, wceVar, 3120, 48, 1444);
                    Unit unit3 = Unit.a;
                    z7 = false;
                    wceVar.w(false);
                }
                o7l o7lVarH1 = ut3.H0(phw.e(r17, 1.0f), y29.G, 0.0f, 2);
                mok mokVarC3 = rj3.c(ka3Var, z7);
                int iHashCode4 = Long.hashCode(wceVar.T);
                q2q q2qVarP4 = wceVar.p();
                o7l o7lVarF4 = e78.F(wceVar, o7lVarH1);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC3, wa1Var);
                h7z.f(wceVar, q2qVarP4, wa1Var2);
                u.A(iHashCode4, wceVar, wa1Var3, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF4, wa1Var4);
                f3 = f2;
                wv7.a(f3, (i6 >> 15) & 14, wceVar, fk3Var.a(r17, jy9.h));
                if (i7 == 1048576) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objO4 = wceVar.o0();
                if (!z8 || objO4 == pk5Var4) {
                    function3 = function1;
                    objO4 = new q0(function3, (byte) 12);
                    wceVar.R0(objO4);
                } else {
                    function3 = function1;
                }
                o(0, wceVar, fk3Var.a(l7lVar, jy9.g), (Function0) objO4);
                jwo.r(wceVar, true, true, true);
            }
            objO6 = new q0(function3, (byte) 8);
            wceVar.R0(objO6);
            pk5Var2 = pk5Var;
            zi3.a(uy1Var, null, (Function0) objO6, null, function2, wceVar, 57344 & (i6 >> 9));
            wceVar.w(true);
            if (jphVar == null) {
                wceVar.F0(-57175188);
                z5 = false;
                wceVar.w(false);
                pk5Var4 = pk5Var2;
            } else {
                wceVar.F0(-57175187);
                o7l o7lVarH2 = ut3.H0(r17, y29.G, 0.0f, 2);
                if (i7 == i5) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objO0 = wceVar.o0();
                if (z3) {
                    pk5Var3 = pk5Var2;
                    if (objO0 == pk5Var3) {
                    }
                    Function0 function9 = (Function0) objO0;
                    if (i7 == i5) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objO1 = wceVar.o0();
                    if (z4) {
                        objO1 = new q0(function3, (byte) 10);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new q0(function3, (byte) 10);
                        wceVar.R0(objO1);
                    }
                    pk5Var4 = pk5Var3;
                    fos.p(jphVar, o7lVarH2, function9, (Function0) objO1, wceVar, 0);
                    wceVar = wceVar;
                    Unit unit4 = Unit.a;
                    z5 = false;
                    wceVar.w(false);
                } else {
                    pk5Var3 = pk5Var2;
                }
                objO0 = new q0(function3, (byte) 9);
                wceVar.R0(objO0);
                Function0 function10 = (Function0) objO0;
                if (i7 == i5) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objO1 = wceVar.o0();
                if (z4) {
                    objO1 = new q0(function3, (byte) 10);
                    wceVar.R0(objO1);
                } else {
                    objO1 = new q0(function3, (byte) 10);
                    wceVar.R0(objO1);
                }
                pk5Var4 = pk5Var3;
                fos.p(jphVar, o7lVarH2, function10, (Function0) objO1, wceVar, 0);
                wceVar = wceVar;
                Unit unit5 = Unit.a;
                z5 = false;
                wceVar.w(false);
            }
            if (rs1Var == null) {
                wceVar.F0(-56751666);
                wceVar.w(z5);
                qa0Var = qa0Var2;
                z7 = z5;
            } else {
                wceVar.F0(-56751665);
                e3o e3oVar2 = e3o.u;
                cpy message2 = rs1Var.getMessage();
                x8g icon2 = rs1Var.getIcon();
                function0 = null;
                c39 c39Var2 = c39.INDEFINITE;
                cta = rs1Var.getCta();
                if (cta != null) {
                    bpyVar = cta.a;
                } else {
                    bpyVar = null;
                }
                cta2 = rs1Var.getCta();
                if (cta2 == null) {
                    wceVar.F0(1412083844);
                } else {
                    wceVar.F0(1412083845);
                    if (i7 == i5) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    zJ = z6 | wceVar.j(cta2);
                    objO2 = wceVar.o0();
                    if (zJ) {
                        objO2 = new q0(function3, cta2);
                        wceVar.R0(objO2);
                    } else {
                        objO2 = new q0(function3, cta2);
                        wceVar.R0(objO2);
                    }
                    function0 = (Function0) objO2;
                }
                b2 = 0;
                wceVar.w(false);
                Function0 function11 = function0;
                objO3 = wceVar.o0();
                if (objO3 == pk5Var4) {
                    objO3 = new au1(b2);
                    wceVar.R0(objO3);
                }
                Function0 function12 = (Function0) objO3;
                qa0Var = qa0Var2;
                e3oVar2.f(message2, function12, null, c39Var2, icon2, null, bpyVar, null, null, function11, null, false, wceVar, 3120, 48, 1444);
                Unit unit6 = Unit.a;
                z7 = false;
                wceVar.w(false);
            }
            o7l o7lVarH3 = ut3.H0(phw.e(r17, 1.0f), y29.G, 0.0f, 2);
            mok mokVarC4 = rj3.c(ka3Var, z7);
            int iHashCode5 = Long.hashCode(wceVar.T);
            q2q q2qVarP5 = wceVar.p();
            o7l o7lVarF5 = e78.F(wceVar, o7lVarH3);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC4, wa1Var);
            h7z.f(wceVar, q2qVarP5, wa1Var2);
            u.A(iHashCode5, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF5, wa1Var4);
            f3 = f2;
            wv7.a(f3, (i6 >> 15) & 14, wceVar, fk3Var.a(r17, jy9.h));
            if (i7 == 1048576) {
                z8 = true;
            } else {
                z8 = false;
            }
            objO4 = wceVar.o0();
            if (z8) {
                function3 = function1;
                objO4 = new q0(function3, (byte) 12);
                wceVar.R0(objO4);
            } else {
                function3 = function1;
                objO4 = new q0(function3, (byte) 12);
                wceVar.R0(objO4);
            }
            o(0, wceVar, fk3Var.a(l7lVar, jy9.g), (Function0) objO4);
            jwo.r(wceVar, true, true, true);
        } else {
            f3 = f2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bu1(z, wy1Var, rs1Var, jphVar, os1Var, f3, function3, function2, o7lVar, i2);
        }
    }

    public static int b0(int i2, byte[] bArr) {
        while (true) {
            int length = bArr.length;
            if (i2 >= length) {
                return length;
            }
            if (bArr[i2] == 0) {
                return i2;
            }
            i2++;
        }
    }

    public static final void c(jf4 jf4Var, o7l o7lVar, rk5 rk5Var, int i2) {
        jf4Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-505637228);
        int i3 = (wceVar.j(jf4Var) ? 4 : 2) | i2 | 48;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(483820702, wceVar, new r0(jf4Var)), wceVar, 3120, 4);
            o7lVar = l7l.b;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hk3(jf4Var, o7lVar, i2, (byte) 6);
        }
    }

    public static int c0(int i2, rd50 rd50Var) {
        byte[] bArr = rd50Var.a;
        int i3 = rd50Var.b;
        int i4 = i3;
        while (true) {
            int i5 = i4 + 1;
            if (i5 >= i3 + i2) {
                return i2;
            }
            if ((bArr[i4] & 255) == 255 && bArr[i5] == 0) {
                System.arraycopy(bArr, i4 + 2, bArr, i5, (i2 - (i4 - i3)) - 2);
                i2--;
            }
            i4 = i5;
        }
    }

    public static final void d(tfg tfgVar, c4e c4eVar, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1641031008);
        int i3 = (wceVar.h(tfgVar) ? 4 : 2) | i2 | (wceVar.j(c4eVar) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), true, null, szr.K(573563626, wceVar, new kic(o7lVar, tfgVar, c4eVar)), wceVar, 3120, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kic(tfgVar, c4eVar, o7lVar, i2, (byte) 2);
        }
    }

    public static g260 d0(byte[] bArr, int i2, int i3) {
        if (i3 >= bArr.length) {
            return o160.v("");
        }
        m160 m160Var = o160.c;
        v060.a(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int iA0 = a0(bArr, i3, i2);
        int i4 = 0;
        while (i3 < iA0) {
            String str = new String(bArr, i3, iA0 - i3, g0(i2));
            int length = objArrCopyOf.length;
            int i5 = i4 + 1;
            int iD = i160.d(length, i5);
            if (iD > length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iD);
            }
            objArrCopyOf[i4] = str;
            i3 = Z(i2) + iA0;
            iA0 = a0(bArr, i3, i2);
            i4 = i5;
        }
        g260 g260VarS = o160.s(i4, objArrCopyOf);
        return g260VarS.isEmpty() ? o160.v("") : g260VarS;
    }

    public static final void e(Function0 function0, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1970833484);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            jy9.r.y(new bpy(R.string.guides_explore_button_text), null, function0, null, xp3.MEDIUM, true, false, null, null, 0, 0, wceVar, ((i3 << 6) & 896) | 221232, 4040);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ug4(function0, i2, (byte) 5);
        }
    }

    public static String e0(byte[] bArr, int i2, int i3, Charset charset) {
        return (i3 <= i2 || i3 > bArr.length) ? "" : new String(bArr, i2, i3 - i2, charset);
    }

    public static final void f(o7l o7lVar, String str, long j2, String str2, Function0 function0, rk5 rk5Var, int i2) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1025646751);
        int i3 = i2 | (wceVar.h(o7lVar) ? 4 : 2) | (wceVar.h(str) ? 32 : 16) | (wceVar.g(j2) ? 256 : 128) | (wceVar.h(str2) ? 2048 : 1024) | (wceVar.j(function0) ? 16384 : 8192);
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            owt owtVarB = pwt.b(32.0f);
            o7l o7lVarO = phw.o(o7lVar, 280.0f, 524.0f);
            o7lVarO.getClass();
            o7l o7lVarN = yg8.n(hzg.i(isg.X(o7lVarO, 12.0f, owtVarB, false, 28), owtVarB), j2, bb20.k);
            ia3 ia3Var = jy9.p;
            g42 g42Var = al6.d;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            int iO = u84.O(280.0f, wceVar);
            float f2 = gn1.i;
            String strQ = nw4.q(iO, u84.O(262.0f, wceVar), str);
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            float f3 = Float.MAX_VALUE;
            if (1.0f <= Float.MAX_VALUE) {
                f3 = 1.0f;
            }
            uvh uvhVar = new uvh(f3, true);
            pcg pcgVar = new pcg((Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
            pcgVar.c = strQ;
            p45.c(pcgVar.a(), null, uvhVar, null, ofj.i, wceVar, 1572912, 4024);
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            o7l o7lVarJ0 = ut3.J0(phw.e(o7lVar.d(new uvh(1.0f > f3 ? Float.MAX_VALUE : 1.0f, true)), 1.0f), 24.0f, 0.0f, 24.0f, 32.0f, 2);
            x05 x05VarA2 = v05.a(g42Var, jy9.o, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarJ0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            p(str2, function0, wceVar, (i3 >> 9) & 126);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iic(o7lVar, str, j2, str2, function0, i2);
        }
    }

    public static String f0(int i2, int i3, int i4, int i5, int i6) {
        return i2 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6));
    }

    public static final void g(o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-598322989);
        int i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            o7l o7lVarN = yg8.n(hzg.i(phw.o(o7lVar, 280.0f, 524.0f), pwt.b(32.0f)), py8.d.d(wceVar), bb20.k);
            x05 x05VarA = v05.a(new j42(24.0f, true, new b31((byte) 25)), jy9.p, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            chg chgVar = chg.v;
            l7l l7lVar = l7l.b;
            chgVar.p(phw.c(phw.e(l7lVar, 1.0f), 0.5f), wceVar, 6);
            o7l o7lVarH0 = ut3.H0(phw.c(phw.e(l7lVar, 1.0f), 0.5f), 12.0f, 0.0f, 2);
            x05 x05VarA2 = v05.a(new j42(12.0f, true, new b31((byte) 25)), jy9.o, wceVar, 6);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarH0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            chgVar.p(phw.g(phw.e(l7lVar, 1.0f), 24.0f), wceVar, 6);
            chgVar.p(phw.g(phw.e(l7lVar, 1.0f), 32.0f), wceVar, 6);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mg(o7lVar, i2, (byte) 27);
        }
    }

    public static Charset g0(int i2) {
        if (i2 == 1) {
            return StandardCharsets.UTF_16;
        }
        if (i2 != 2) {
            return i2 != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8;
        }
        return StandardCharsets.UTF_16BE;
    }

    public static final void h(Function0 function0, rk5 rk5Var, int i2) {
        wce wceVar;
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1934508914);
        int i3 = (wceVar2.j(function0) ? 4 : 2) | i2;
        if (wceVar2.t0(i3 & 1, (i3 & 3) != 2)) {
            wceVar = wceVar2;
            oo3.h(cn3.o0(2131231252, wceVar2, 0), uq50.d0(wceVar2, R.string.guides_entry_national_parks), jq6.n(1.0f, phw.e(ut3.J0(l7l.b, 0.0f, 48.0f, 0.0f, 0.0f, 13), 1.0f), false), jy9.g, ofj.i, 0.0f, null, wceVar, 28040, 96);
            nh60.i(null, wceVar, 0);
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(551544772, wceVar, new zw(function0, (byte) 11)), wceVar, 3072, 6);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zw(function0, i2, (byte) 12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006b A[Catch: all -> 0x0020, TryCatch #0 {all -> 0x0020, blocks: (B:3:0x0006, B:7:0x0013, B:20:0x003e, B:23:0x0049, B:25:0x006b, B:29:0x0071, B:41:0x008d, B:42:0x008f, B:45:0x0095, B:48:0x009f, B:31:0x007b, B:35:0x0082, B:10:0x0023), top: B:54:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0070  */
    /* JADX WARN: Code duplicated, block: B:30:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x007b A[Catch: all -> 0x0020, TryCatch #0 {all -> 0x0020, blocks: (B:3:0x0006, B:7:0x0013, B:20:0x003e, B:23:0x0049, B:25:0x006b, B:29:0x0071, B:41:0x008d, B:42:0x008f, B:45:0x0095, B:48:0x009f, B:31:0x007b, B:35:0x0082, B:10:0x0023), top: B:54:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x007f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0081  */
    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    /* JADX WARN: Code duplicated, block: B:38:0x0087  */
    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x008d A[Catch: all -> 0x0020, TryCatch #0 {all -> 0x0020, blocks: (B:3:0x0006, B:7:0x0013, B:20:0x003e, B:23:0x0049, B:25:0x006b, B:29:0x0071, B:41:0x008d, B:42:0x008f, B:45:0x0095, B:48:0x009f, B:31:0x007b, B:35:0x0082, B:10:0x0023), top: B:54:0x0006 }] */
    public static boolean h0(rd50 rd50Var, int i2, int i3, boolean z) {
        boolean z2;
        int iV;
        long jV;
        int iX;
        int i4;
        int i5 = rd50Var.b;
        while (true) {
            try {
                z2 = true;
                z2 = true;
                int i6 = 1;
                int i7 = 1;
                if (rd50Var.n() >= i3) {
                    if (i2 >= 3) {
                        iV = rd50Var.o();
                        jV = rd50Var.B();
                        iX = rd50Var.x();
                    } else {
                        iV = rd50Var.v();
                        jV = rd50Var.v();
                        iX = 0;
                    }
                    if (iV != 0 || jV != 0 || iX != 0) {
                        if (i2 != 4 || z) {
                            if (i2 == 4) {
                                if ((iX & 64) != 0) {
                                    i6 = 0;
                                }
                                int i8 = i6;
                                i7 = iX & 1;
                                i4 = i8;
                            } else if (i2 == 3) {
                                if ((iX & 32) != 0) {
                                    i4 = 1;
                                } else {
                                    i4 = 0;
                                }
                                if ((iX & 128) != 0) {
                                    i7 = 0;
                                }
                            } else {
                                i4 = 0;
                                i7 = 0;
                            }
                            if (i7 != 0) {
                                i4 += 4;
                            }
                            if (jV >= i4 && rd50Var.n() >= jV) {
                                rd50Var.k((int) jV);
                            }
                        } else if ((8421504 & jV) == 0) {
                            long j2 = ((jV >> 16) & 255) << 14;
                            jV = ((jV >> 24) << 21) | j2 | (jV & 255) | (((jV >> 8) & 255) << 7);
                            if (i2 == 4) {
                                if ((iX & 64) != 0) {
                                    i6 = 0;
                                }
                                int i9 = i6;
                                i7 = iX & 1;
                                i4 = i9;
                            } else if (i2 == 3) {
                                if ((iX & 32) != 0) {
                                    i4 = 1;
                                } else {
                                    i4 = 0;
                                }
                                if ((iX & 128) != 0) {
                                    i7 = 0;
                                }
                            } else {
                                i4 = 0;
                                i7 = 0;
                            }
                            if (i7 != 0) {
                                i4 += 4;
                            }
                            if (jV >= i4) {
                                rd50Var.k((int) jV);
                            }
                        }
                        z2 = false;
                        break;
                    }
                    break;
                }
                break;
            } catch (Throwable th) {
                rd50Var.j(i5);
                throw th;
            }
        }
        rd50Var.j(i5);
        return z2;
    }

    public static final void i(lnh lnhVar, Function0 function0, c4e c4eVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1217847800);
        int i3 = (wceVar.h(lnhVar) ? 4 : 2) | i2 | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(c4eVar) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            b39.b(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1219298887, wceVar, new tef(lnhVar, function0, c4eVar)), wceVar, 3120, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new tef(lnhVar, function0, c4eVar, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:153:0x0269  */
    /* JADX WARN: Code duplicated, block: B:154:0x026b  */
    /* JADX WARN: Code duplicated, block: B:158:0x0272  */
    /* JADX WARN: Code duplicated, block: B:159:0x0278  */
    /* JADX WARN: Code duplicated, block: B:161:0x027c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:167:0x0295 A[Catch: all -> 0x012e, Exception -> 0x0253, OutOfMemoryError -> 0x0258, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x012e, blocks: (B:83:0x0103, B:92:0x013c, B:95:0x0143, B:106:0x016d, B:109:0x019f, B:117:0x01ca, B:119:0x01de, B:121:0x01e5, B:120:0x01e1, B:135:0x0204, B:137:0x021b, B:139:0x0242, B:141:0x0249, B:140:0x0245, B:164:0x0282, B:167:0x0295, B:169:0x029e, B:180:0x02e1, B:182:0x02fe, B:184:0x0305, B:183:0x0301, B:177:0x02c1, B:179:0x02dd, B:196:0x0323, B:202:0x0364, B:206:0x0398, B:210:0x03a5, B:211:0x03ab, B:213:0x03af, B:215:0x03b6, B:216:0x03ba, B:224:0x03db, B:228:0x0400, B:230:0x040b, B:231:0x0437, B:232:0x0442, B:234:0x0446, B:236:0x044d, B:237:0x0451, B:242:0x046a, B:249:0x047b, B:251:0x04a6, B:252:0x04b5, B:253:0x04c0), top: B:265:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:177:0x02c1 A[Catch: all -> 0x012e, Exception -> 0x02bb, OutOfMemoryError -> 0x02be, TryCatch #7 {all -> 0x012e, blocks: (B:83:0x0103, B:92:0x013c, B:95:0x0143, B:106:0x016d, B:109:0x019f, B:117:0x01ca, B:119:0x01de, B:121:0x01e5, B:120:0x01e1, B:135:0x0204, B:137:0x021b, B:139:0x0242, B:141:0x0249, B:140:0x0245, B:164:0x0282, B:167:0x0295, B:169:0x029e, B:180:0x02e1, B:182:0x02fe, B:184:0x0305, B:183:0x0301, B:177:0x02c1, B:179:0x02dd, B:196:0x0323, B:202:0x0364, B:206:0x0398, B:210:0x03a5, B:211:0x03ab, B:213:0x03af, B:215:0x03b6, B:216:0x03ba, B:224:0x03db, B:228:0x0400, B:230:0x040b, B:231:0x0437, B:232:0x0442, B:234:0x0446, B:236:0x044d, B:237:0x0451, B:242:0x046a, B:249:0x047b, B:251:0x04a6, B:252:0x04b5, B:253:0x04c0), top: B:265:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x02dd A[Catch: all -> 0x012e, Exception -> 0x02bb, OutOfMemoryError -> 0x02be, TryCatch #7 {all -> 0x012e, blocks: (B:83:0x0103, B:92:0x013c, B:95:0x0143, B:106:0x016d, B:109:0x019f, B:117:0x01ca, B:119:0x01de, B:121:0x01e5, B:120:0x01e1, B:135:0x0204, B:137:0x021b, B:139:0x0242, B:141:0x0249, B:140:0x0245, B:164:0x0282, B:167:0x0295, B:169:0x029e, B:180:0x02e1, B:182:0x02fe, B:184:0x0305, B:183:0x0301, B:177:0x02c1, B:179:0x02dd, B:196:0x0323, B:202:0x0364, B:206:0x0398, B:210:0x03a5, B:211:0x03ab, B:213:0x03af, B:215:0x03b6, B:216:0x03ba, B:224:0x03db, B:228:0x0400, B:230:0x040b, B:231:0x0437, B:232:0x0442, B:234:0x0446, B:236:0x044d, B:237:0x0451, B:242:0x046a, B:249:0x047b, B:251:0x04a6, B:252:0x04b5, B:253:0x04c0), top: B:265:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:182:0x02fe A[Catch: all -> 0x012e, Exception -> 0x02bb, OutOfMemoryError -> 0x02be, TryCatch #7 {all -> 0x012e, blocks: (B:83:0x0103, B:92:0x013c, B:95:0x0143, B:106:0x016d, B:109:0x019f, B:117:0x01ca, B:119:0x01de, B:121:0x01e5, B:120:0x01e1, B:135:0x0204, B:137:0x021b, B:139:0x0242, B:141:0x0249, B:140:0x0245, B:164:0x0282, B:167:0x0295, B:169:0x029e, B:180:0x02e1, B:182:0x02fe, B:184:0x0305, B:183:0x0301, B:177:0x02c1, B:179:0x02dd, B:196:0x0323, B:202:0x0364, B:206:0x0398, B:210:0x03a5, B:211:0x03ab, B:213:0x03af, B:215:0x03b6, B:216:0x03ba, B:224:0x03db, B:228:0x0400, B:230:0x040b, B:231:0x0437, B:232:0x0442, B:234:0x0446, B:236:0x044d, B:237:0x0451, B:242:0x046a, B:249:0x047b, B:251:0x04a6, B:252:0x04b5, B:253:0x04c0), top: B:265:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x0301 A[Catch: all -> 0x012e, Exception -> 0x02bb, OutOfMemoryError -> 0x02be, TryCatch #7 {all -> 0x012e, blocks: (B:83:0x0103, B:92:0x013c, B:95:0x0143, B:106:0x016d, B:109:0x019f, B:117:0x01ca, B:119:0x01de, B:121:0x01e5, B:120:0x01e1, B:135:0x0204, B:137:0x021b, B:139:0x0242, B:141:0x0249, B:140:0x0245, B:164:0x0282, B:167:0x0295, B:169:0x029e, B:180:0x02e1, B:182:0x02fe, B:184:0x0305, B:183:0x0301, B:177:0x02c1, B:179:0x02dd, B:196:0x0323, B:202:0x0364, B:206:0x0398, B:210:0x03a5, B:211:0x03ab, B:213:0x03af, B:215:0x03b6, B:216:0x03ba, B:224:0x03db, B:228:0x0400, B:230:0x040b, B:231:0x0437, B:232:0x0442, B:234:0x0446, B:236:0x044d, B:237:0x0451, B:242:0x046a, B:249:0x047b, B:251:0x04a6, B:252:0x04b5, B:253:0x04c0), top: B:265:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:187:0x0311  */
    /* JADX WARN: Code duplicated, block: B:197:0x035a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:198:0x035c  */
    /* JADX WARN: Code duplicated, block: B:218:0x03cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:219:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:243:0x046f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:244:0x0471  */
    /* JADX WARN: Code duplicated, block: B:259:0x04df  */
    /* JADX WARN: Instruction removed from duplicated block: B:259:0x04df, please report this as an issue */
    public static pu30 i0(int i2, rd50 rd50Var, boolean z, w5u w5uVar) {
        int iW;
        int i3;
        int i4;
        boolean z2;
        boolean z3;
        boolean z4;
        pu30 pu30Var;
        int i5;
        pu30 ku30Var;
        pu30 su30Var;
        int i6;
        byte[] bArr;
        int iB0;
        String strB;
        int iZ;
        byte[] bArrCopyOfRange;
        String strConcat;
        int iT = rd50Var.t();
        int iT2 = rd50Var.t();
        int iT3 = rd50Var.t();
        int iT4 = i2 >= 3 ? rd50Var.t() : 0;
        if (i2 == 4) {
            iW = rd50Var.w();
            if (!z) {
                iW = ((iW >> 24) << 21) | (iW & 255) | (((iW >> 8) & 255) << 7) | (((iW >> 16) & 255) << 14);
            }
        } else {
            iW = i2 == 3 ? rd50Var.w() : rd50Var.v();
        }
        int iX = i2 >= 3 ? rd50Var.x() : 0;
        if (iT == 0 && iT2 == 0 && iT3 == 0 && iT4 == 0 && iW == 0 && iX == 0) {
            rd50Var.j(rd50Var.c);
            return null;
        }
        int i7 = rd50Var.b + iW;
        String str = "Id3Decoder";
        if (i7 > rd50Var.c) {
            uwm.T("Id3Decoder", "Frame size exceeds remaining tag data");
            rd50Var.j(rd50Var.c);
            return null;
        }
        if (w5uVar != null) {
            rd50Var.j(i7);
            return null;
        }
        if (i2 == 3) {
            int i8 = iX & 64;
            i3 = (iX & 128) != 0 ? 1 : 0;
            z4 = false;
            z3 = i8 != 0;
            z2 = (iX & 32) != 0;
            i4 = i3;
        } else if (i2 == 4) {
            boolean z5 = (iX & 64) != 0;
            int i9 = (iX & 8) != 0 ? 1 : 0;
            z3 = (iX & 4) != 0;
            z4 = (iX & 2) != 0;
            i4 = iX & 1;
            int i10 = i9;
            z2 = z5;
            i3 = i10;
        } else {
            i3 = 0;
            i4 = 0;
            z2 = false;
            z3 = false;
            z4 = false;
        }
        if (i3 != 0 || z3) {
            uwm.T("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            rd50Var.j(i7);
            return null;
        }
        if (z2) {
            rd50Var.k(1);
            iW--;
        }
        if (i4 != 0) {
            rd50Var.k(4);
            iW -= 4;
        }
        if (z4) {
            iW = c0(iW, rd50Var);
        }
        try {
            try {
                if (iT == 84 && iT2 == 88 && iT3 == 88 && (i2 == 2 || iT4 == 88)) {
                    if (iW <= 0) {
                        ku30Var = null;
                    } else {
                        int iT5 = rd50Var.t();
                        int i11 = iW - 1;
                        byte[] bArr2 = new byte[i11];
                        rd50Var.f(bArr2, 0, i11);
                        int iA0 = a0(bArr2, 0, iT5);
                        ku30Var = new uu30("TXXX", new String(bArr2, 0, iA0, g0(iT5)), d0(bArr2, iT5, iA0 + Z(iT5)));
                    }
                    str = "Id3Decoder";
                } else {
                    if (iT == 84) {
                        String strF0 = f0(i2, 84, iT2, iT3, iT4);
                        if (iW > 0) {
                            int iT6 = rd50Var.t();
                            int i12 = iW - 1;
                            byte[] bArr3 = new byte[i12];
                            rd50Var.f(bArr3, 0, i12);
                            ku30Var = new uu30(strF0, null, d0(bArr3, iT6, 0));
                        }
                        str = "Id3Decoder";
                    } else {
                        if (iT == 87) {
                            if (iT2 != 88 || iT3 != 88 || (i2 != 2 && iT4 != 88)) {
                                i5 = 87;
                            } else if (iW > 0) {
                                int iT7 = rd50Var.t();
                                int i13 = iW - 1;
                                byte[] bArr4 = new byte[i13];
                                rd50Var.f(bArr4, 0, i13);
                                int iA1 = a0(bArr4, 0, iT7);
                                String str2 = new String(bArr4, 0, iA1, g0(iT7));
                                int iZ2 = iA1 + Z(iT7);
                                ku30Var = new vu30("WXXX", str2, e0(bArr4, iZ2, b0(iZ2, bArr4), StandardCharsets.ISO_8859_1));
                            }
                            str = "Id3Decoder";
                        } else {
                            i5 = iT;
                        }
                        if (i5 == 87) {
                            String strF1 = f0(i2, 87, iT2, iT3, iT4);
                            byte[] bArr5 = new byte[iW];
                            rd50Var.f(bArr5, 0, iW);
                            ku30Var = new vu30(strF1, null, new String(bArr5, 0, b0(0, bArr5), StandardCharsets.ISO_8859_1));
                        } else {
                            if (i5 == 80) {
                                if (iT2 == 82 && iT3 == 73 && iT4 == 86) {
                                    byte[] bArr6 = new byte[iW];
                                    rd50Var.f(bArr6, 0, iW);
                                    int iB1 = b0(0, bArr6);
                                    String str3 = new String(bArr6, 0, iB1, StandardCharsets.ISO_8859_1);
                                    int i14 = iB1 + 1;
                                    ku30Var = new tu30(str3, iW <= i14 ? vi50.f : Arrays.copyOfRange(bArr6, i14, iW));
                                } else {
                                    i5 = 80;
                                }
                            }
                            try {
                                if (i5 != 71) {
                                    try {
                                        if (i2 == 2) {
                                            if (i5 != 80 && iT2 == 73 && iT3 == 67) {
                                                int iT8 = rd50Var.t();
                                                Charset charsetG0 = g0(iT8);
                                                i6 = iW - 1;
                                                bArr = new byte[i6];
                                                rd50Var.f(bArr, 0, i6);
                                                if (i2 == 2) {
                                                    iT = iT;
                                                    strConcat = "image/".concat(String.valueOf(gz50.b(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1))));
                                                    if ("image/jpg".equals(strConcat)) {
                                                        strConcat = "image/jpeg";
                                                    }
                                                    strB = strConcat;
                                                    iB0 = 2;
                                                } else {
                                                    iT = iT;
                                                    iB0 = b0(0, bArr);
                                                    strB = gz50.b(new String(bArr, 0, iB0, StandardCharsets.ISO_8859_1));
                                                    if (strB.indexOf(47) == -1) {
                                                        strB = "image/".concat(strB);
                                                    }
                                                }
                                                int i15 = bArr[iB0 + 1] & 255;
                                                int i16 = iB0 + 2;
                                                int iA2 = a0(bArr, i16, iT8);
                                                String str4 = new String(bArr, i16, iA2 - i16, charsetG0);
                                                iZ = iA2 + Z(iT8);
                                                if (i6 <= iZ) {
                                                    bArrCopyOfRange = vi50.f;
                                                } else {
                                                    bArrCopyOfRange = Arrays.copyOfRange(bArr, iZ, i6);
                                                }
                                                ku30Var = new ju30(i15, strB, str4, bArrCopyOfRange);
                                            } else {
                                                iT = iT;
                                                if (i5 == 67 || iT2 != 79 || iT3 != 77 || (iT4 != 77 && i2 != 2)) {
                                                    if (i5 != 67 && iT2 == 72 && iT3 == 65 && iT4 == 80) {
                                                        int i17 = rd50Var.b;
                                                        int iB2 = b0(i17, rd50Var.a);
                                                        String str5 = new String(rd50Var.a, i17, iB2 - i17, StandardCharsets.ISO_8859_1);
                                                        rd50Var.j(iB2 + 1);
                                                        int iO = rd50Var.o();
                                                        int iO2 = rd50Var.o();
                                                        long jB = rd50Var.B();
                                                        long j2 = jB == 4294967295L ? -1L : jB;
                                                        long jB2 = rd50Var.B();
                                                        long j3 = jB2 == 4294967295L ? -1L : jB2;
                                                        ArrayList arrayList = new ArrayList();
                                                        int i18 = i17 + iW;
                                                        while (rd50Var.b < i18) {
                                                            pu30 pu30VarI0 = i0(i2, rd50Var, z, null);
                                                            if (pu30VarI0 != null) {
                                                                arrayList.add(pu30VarI0);
                                                            }
                                                        }
                                                        su30Var = new lu30(str5, iO, iO2, j2, j3, (pu30[]) arrayList.toArray(new pu30[0]));
                                                    } else if (i5 != 67 && iT2 == 84 && iT3 == 79 && iT4 == 67) {
                                                        int i19 = rd50Var.b;
                                                        int iB3 = b0(i19, rd50Var.a);
                                                        String str6 = new String(rd50Var.a, i19, iB3 - i19, StandardCharsets.ISO_8859_1);
                                                        rd50Var.j(iB3 + 1);
                                                        int iT9 = rd50Var.t();
                                                        boolean z6 = (iT9 & 2) != 0;
                                                        int i20 = iT9 & 1;
                                                        int iT10 = rd50Var.t();
                                                        String[] strArr = new String[iT10];
                                                        int i21 = 0;
                                                        while (i21 < iT10) {
                                                            int i22 = rd50Var.b;
                                                            int iB4 = b0(i22, rd50Var.a);
                                                            strArr[i21] = new String(rd50Var.a, i22, iB4 - i22, StandardCharsets.ISO_8859_1);
                                                            rd50Var.j(iB4 + 1);
                                                            i21++;
                                                            i19 = i19;
                                                            iT10 = iT10;
                                                            str6 = str6;
                                                        }
                                                        int i23 = i19;
                                                        String str7 = str6;
                                                        ArrayList arrayList2 = new ArrayList();
                                                        int i24 = i23 + iW;
                                                        while (rd50Var.b < i24) {
                                                            pu30 pu30VarI1 = i0(i2, rd50Var, z, null);
                                                            if (pu30VarI1 != null) {
                                                                arrayList2.add(pu30VarI1);
                                                            }
                                                        }
                                                        su30Var = new mu30(str7, z6, 1 == i20, strArr, (pu30[]) arrayList2.toArray(new pu30[0]));
                                                    } else if (i5 != 77 && iT2 == 76 && iT3 == 76 && iT4 == 84) {
                                                        int iX2 = rd50Var.x();
                                                        int iV = rd50Var.v();
                                                        int iV2 = rd50Var.v();
                                                        int iT11 = rd50Var.t();
                                                        int iT12 = rd50Var.t();
                                                        xb4 xb4Var = new xb4((byte) 4);
                                                        xb4Var.G(rd50Var);
                                                        int i25 = ((iW - 10) * 8) / (iT11 + iT12);
                                                        int[] iArr = new int[i25];
                                                        int[] iArr2 = new int[i25];
                                                        for (int i26 = 0; i26 < i25; i26++) {
                                                            int iV3 = xb4Var.v(iT11);
                                                            int iV4 = xb4Var.v(iT12);
                                                            iArr[i26] = iV3;
                                                            iArr2[i26] = iV4;
                                                        }
                                                        su30Var = new su30(iArr, iX2, iV, iArr2, iV2);
                                                    } else {
                                                        String strF2 = f0(i2, i5, iT2, iT3, iT4);
                                                        byte[] bArr7 = new byte[iW];
                                                        rd50Var.f(bArr7, 0, iW);
                                                        ku30Var = new ku30(strF2, bArr7);
                                                    }
                                                    ku30Var = su30Var;
                                                } else if (iW < 4) {
                                                    ku30Var = null;
                                                } else {
                                                    int iT13 = rd50Var.t();
                                                    Charset charsetG1 = g0(iT13);
                                                    byte[] bArr8 = new byte[3];
                                                    rd50Var.f(bArr8, 0, 3);
                                                    String str8 = new String(bArr8, 0, 3);
                                                    int i27 = iW - 4;
                                                    byte[] bArr9 = new byte[i27];
                                                    rd50Var.f(bArr9, 0, i27);
                                                    int iA3 = a0(bArr9, 0, iT13);
                                                    String str9 = new String(bArr9, 0, iA3, charsetG1);
                                                    int iZ3 = iA3 + Z(iT13);
                                                    ku30Var = new nu30(str8, str9, e0(bArr9, iZ3, a0(bArr9, iZ3, iT13), charsetG1));
                                                }
                                            }
                                        } else if (i5 != 65 && iT2 == 80 && iT3 == 73 && iT4 == 67) {
                                            int iT14 = rd50Var.t();
                                            Charset charsetG2 = g0(iT14);
                                            i6 = iW - 1;
                                            bArr = new byte[i6];
                                            rd50Var.f(bArr, 0, i6);
                                            if (i2 == 2) {
                                                iT = iT;
                                                strConcat = "image/".concat(String.valueOf(gz50.b(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1))));
                                                if ("image/jpg".equals(strConcat)) {
                                                    strConcat = "image/jpeg";
                                                }
                                                strB = strConcat;
                                                iB0 = 2;
                                            } else {
                                                iT = iT;
                                                iB0 = b0(0, bArr);
                                                strB = gz50.b(new String(bArr, 0, iB0, StandardCharsets.ISO_8859_1));
                                                if (strB.indexOf(47) == -1) {
                                                    strB = "image/".concat(strB);
                                                }
                                            }
                                            int i110 = bArr[iB0 + 1] & 255;
                                            int i111 = iB0 + 2;
                                            int iA4 = a0(bArr, i111, iT14);
                                            String str10 = new String(bArr, i111, iA4 - i111, charsetG2);
                                            iZ = iA4 + Z(iT14);
                                            if (i6 <= iZ) {
                                                bArrCopyOfRange = vi50.f;
                                            } else {
                                                bArrCopyOfRange = Arrays.copyOfRange(bArr, iZ, i6);
                                            }
                                            ku30Var = new ju30(i110, strB, str10, bArrCopyOfRange);
                                        } else {
                                            iT = iT;
                                            if (i5 == 67) {
                                                if (i5 != 67) {
                                                    if (i5 != 67) {
                                                        if (i5 != 77) {
                                                        }
                                                        String strF3 = f0(i2, i5, iT2, iT3, iT4);
                                                        byte[] bArr10 = new byte[iW];
                                                        rd50Var.f(bArr10, 0, iW);
                                                        ku30Var = new ku30(strF3, bArr10);
                                                    } else {
                                                        if (i5 != 77) {
                                                        }
                                                        String strF4 = f0(i2, i5, iT2, iT3, iT4);
                                                        byte[] bArr11 = new byte[iW];
                                                        rd50Var.f(bArr11, 0, iW);
                                                        ku30Var = new ku30(strF4, bArr11);
                                                    }
                                                } else if (i5 != 67) {
                                                    if (i5 != 77) {
                                                    }
                                                    String strF5 = f0(i2, i5, iT2, iT3, iT4);
                                                    byte[] bArr12 = new byte[iW];
                                                    rd50Var.f(bArr12, 0, iW);
                                                    ku30Var = new ku30(strF5, bArr12);
                                                } else {
                                                    if (i5 != 77) {
                                                    }
                                                    String strF6 = f0(i2, i5, iT2, iT3, iT4);
                                                    byte[] bArr13 = new byte[iW];
                                                    rd50Var.f(bArr13, 0, iW);
                                                    ku30Var = new ku30(strF6, bArr13);
                                                }
                                            } else if (i5 != 67) {
                                                if (i5 != 67) {
                                                    if (i5 != 77) {
                                                    }
                                                    String strF7 = f0(i2, i5, iT2, iT3, iT4);
                                                    byte[] bArr14 = new byte[iW];
                                                    rd50Var.f(bArr14, 0, iW);
                                                    ku30Var = new ku30(strF7, bArr14);
                                                } else {
                                                    if (i5 != 77) {
                                                    }
                                                    String strF8 = f0(i2, i5, iT2, iT3, iT4);
                                                    byte[] bArr15 = new byte[iW];
                                                    rd50Var.f(bArr15, 0, iW);
                                                    ku30Var = new ku30(strF8, bArr15);
                                                }
                                            } else if (i5 != 67) {
                                                if (i5 != 77) {
                                                }
                                                String strF9 = f0(i2, i5, iT2, iT3, iT4);
                                                byte[] bArr16 = new byte[iW];
                                                rd50Var.f(bArr16, 0, iW);
                                                ku30Var = new ku30(strF9, bArr16);
                                            } else {
                                                if (i5 != 77) {
                                                }
                                                String strF10 = f0(i2, i5, iT2, iT3, iT4);
                                                byte[] bArr17 = new byte[iW];
                                                rd50Var.f(bArr17, 0, iW);
                                                ku30Var = new ku30(strF10, bArr17);
                                            }
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        rd50Var.j(i7);
                                        pu30Var = null;
                                    } catch (OutOfMemoryError e3) {
                                        e = e3;
                                        rd50Var.j(i7);
                                        pu30Var = null;
                                    }
                                } else if (iT2 != 69 || iT3 != 79) {
                                    i5 = 71;
                                    if (i2 == 2) {
                                        if (i5 != 80) {
                                        }
                                        iT = iT;
                                        if (i5 == 67) {
                                            if (i5 != 67) {
                                                if (i5 != 67) {
                                                    if (i5 != 77) {
                                                    }
                                                    String strF11 = f0(i2, i5, iT2, iT3, iT4);
                                                    byte[] bArr18 = new byte[iW];
                                                    rd50Var.f(bArr18, 0, iW);
                                                    ku30Var = new ku30(strF11, bArr18);
                                                } else {
                                                    if (i5 != 77) {
                                                    }
                                                    String strF12 = f0(i2, i5, iT2, iT3, iT4);
                                                    byte[] bArr19 = new byte[iW];
                                                    rd50Var.f(bArr19, 0, iW);
                                                    ku30Var = new ku30(strF12, bArr19);
                                                }
                                            } else if (i5 != 67) {
                                                if (i5 != 77) {
                                                }
                                                String strF13 = f0(i2, i5, iT2, iT3, iT4);
                                                byte[] bArr110 = new byte[iW];
                                                rd50Var.f(bArr110, 0, iW);
                                                ku30Var = new ku30(strF13, bArr110);
                                            } else {
                                                if (i5 != 77) {
                                                }
                                                String strF14 = f0(i2, i5, iT2, iT3, iT4);
                                                byte[] bArr111 = new byte[iW];
                                                rd50Var.f(bArr111, 0, iW);
                                                ku30Var = new ku30(strF14, bArr111);
                                            }
                                        } else if (i5 != 67) {
                                            if (i5 != 67) {
                                                if (i5 != 77) {
                                                }
                                                String strF15 = f0(i2, i5, iT2, iT3, iT4);
                                                byte[] bArr112 = new byte[iW];
                                                rd50Var.f(bArr112, 0, iW);
                                                ku30Var = new ku30(strF15, bArr112);
                                            } else {
                                                if (i5 != 77) {
                                                }
                                                String strF16 = f0(i2, i5, iT2, iT3, iT4);
                                                byte[] bArr113 = new byte[iW];
                                                rd50Var.f(bArr113, 0, iW);
                                                ku30Var = new ku30(strF16, bArr113);
                                            }
                                        } else if (i5 != 67) {
                                            if (i5 != 77) {
                                            }
                                            String strF17 = f0(i2, i5, iT2, iT3, iT4);
                                            byte[] bArr114 = new byte[iW];
                                            rd50Var.f(bArr114, 0, iW);
                                            ku30Var = new ku30(strF17, bArr114);
                                        } else {
                                            if (i5 != 77) {
                                            }
                                            String strF18 = f0(i2, i5, iT2, iT3, iT4);
                                            byte[] bArr115 = new byte[iW];
                                            rd50Var.f(bArr115, 0, iW);
                                            ku30Var = new ku30(strF18, bArr115);
                                        }
                                    } else {
                                        if (i5 != 65) {
                                        }
                                        iT = iT;
                                        if (i5 == 67) {
                                            if (i5 != 67) {
                                                if (i5 != 67) {
                                                    if (i5 != 77) {
                                                    }
                                                    String strF19 = f0(i2, i5, iT2, iT3, iT4);
                                                    byte[] bArr116 = new byte[iW];
                                                    rd50Var.f(bArr116, 0, iW);
                                                    ku30Var = new ku30(strF19, bArr116);
                                                } else {
                                                    if (i5 != 77) {
                                                    }
                                                    String strF110 = f0(i2, i5, iT2, iT3, iT4);
                                                    byte[] bArr117 = new byte[iW];
                                                    rd50Var.f(bArr117, 0, iW);
                                                    ku30Var = new ku30(strF110, bArr117);
                                                }
                                            } else if (i5 != 67) {
                                                if (i5 != 77) {
                                                }
                                                String strF111 = f0(i2, i5, iT2, iT3, iT4);
                                                byte[] bArr118 = new byte[iW];
                                                rd50Var.f(bArr118, 0, iW);
                                                ku30Var = new ku30(strF111, bArr118);
                                            } else {
                                                if (i5 != 77) {
                                                }
                                                String strF112 = f0(i2, i5, iT2, iT3, iT4);
                                                byte[] bArr119 = new byte[iW];
                                                rd50Var.f(bArr119, 0, iW);
                                                ku30Var = new ku30(strF112, bArr119);
                                            }
                                        } else if (i5 != 67) {
                                            if (i5 != 67) {
                                                if (i5 != 77) {
                                                }
                                                String strF113 = f0(i2, i5, iT2, iT3, iT4);
                                                byte[] bArr1110 = new byte[iW];
                                                rd50Var.f(bArr1110, 0, iW);
                                                ku30Var = new ku30(strF113, bArr1110);
                                            } else {
                                                if (i5 != 77) {
                                                }
                                                String strF114 = f0(i2, i5, iT2, iT3, iT4);
                                                byte[] bArr1111 = new byte[iW];
                                                rd50Var.f(bArr1111, 0, iW);
                                                ku30Var = new ku30(strF114, bArr1111);
                                            }
                                        } else if (i5 != 67) {
                                            if (i5 != 77) {
                                            }
                                            String strF115 = f0(i2, i5, iT2, iT3, iT4);
                                            byte[] bArr1112 = new byte[iW];
                                            rd50Var.f(bArr1112, 0, iW);
                                            ku30Var = new ku30(strF115, bArr1112);
                                        } else {
                                            if (i5 != 77) {
                                            }
                                            String strF116 = f0(i2, i5, iT2, iT3, iT4);
                                            byte[] bArr1113 = new byte[iW];
                                            rd50Var.f(bArr1113, 0, iW);
                                            ku30Var = new ku30(strF116, bArr1113);
                                        }
                                    }
                                } else if (iT4 == 66 || i2 == 2) {
                                    try {
                                        int iT15 = rd50Var.t();
                                        Charset charsetG3 = g0(iT15);
                                        int i28 = iW - 1;
                                        byte[] bArr20 = new byte[i28];
                                        rd50Var.f(bArr20, 0, i28);
                                        int iB5 = b0(0, bArr20);
                                        str = "Id3Decoder";
                                        String strE = x540.e(new String(bArr20, 0, iB5, StandardCharsets.ISO_8859_1));
                                        int i29 = iB5 + 1;
                                        int iA5 = a0(bArr20, i29, iT15);
                                        String strE0 = e0(bArr20, i29, iA5, charsetG3);
                                        int iZ4 = iA5 + Z(iT15);
                                        int iA6 = a0(bArr20, iZ4, iT15);
                                        String strE1 = e0(bArr20, iZ4, iA6, charsetG3);
                                        int iZ5 = iA6 + Z(iT15);
                                        iT = iT;
                                        ku30Var = new ou30(strE, strE0, strE1, i28 <= iZ5 ? vi50.f : Arrays.copyOfRange(bArr20, iZ5, i28));
                                    } catch (Exception e4) {
                                        e = e4;
                                        str = "Id3Decoder";
                                        rd50Var.j(i7);
                                        pu30Var = null;
                                    } catch (OutOfMemoryError e5) {
                                        e = e5;
                                        str = "Id3Decoder";
                                        rd50Var.j(i7);
                                        pu30Var = null;
                                    }
                                } else {
                                    i5 = 71;
                                    if (i2 == 2) {
                                        if (i5 != 80) {
                                        }
                                        iT = iT;
                                        if (i5 == 67) {
                                            if (i5 != 67) {
                                                if (i5 != 67) {
                                                    if (i5 != 77) {
                                                    }
                                                    String strF117 = f0(i2, i5, iT2, iT3, iT4);
                                                    byte[] bArr1114 = new byte[iW];
                                                    rd50Var.f(bArr1114, 0, iW);
                                                    ku30Var = new ku30(strF117, bArr1114);
                                                } else {
                                                    if (i5 != 77) {
                                                    }
                                                    String strF118 = f0(i2, i5, iT2, iT3, iT4);
                                                    byte[] bArr1115 = new byte[iW];
                                                    rd50Var.f(bArr1115, 0, iW);
                                                    ku30Var = new ku30(strF118, bArr1115);
                                                }
                                            } else if (i5 != 67) {
                                                if (i5 != 77) {
                                                }
                                                String strF119 = f0(i2, i5, iT2, iT3, iT4);
                                                byte[] bArr1116 = new byte[iW];
                                                rd50Var.f(bArr1116, 0, iW);
                                                ku30Var = new ku30(strF119, bArr1116);
                                            } else {
                                                if (i5 != 77) {
                                                }
                                                String strF1110 = f0(i2, i5, iT2, iT3, iT4);
                                                byte[] bArr1117 = new byte[iW];
                                                rd50Var.f(bArr1117, 0, iW);
                                                ku30Var = new ku30(strF1110, bArr1117);
                                            }
                                        } else if (i5 != 67) {
                                            if (i5 != 67) {
                                                if (i5 != 77) {
                                                }
                                                String strF1111 = f0(i2, i5, iT2, iT3, iT4);
                                                byte[] bArr1118 = new byte[iW];
                                                rd50Var.f(bArr1118, 0, iW);
                                                ku30Var = new ku30(strF1111, bArr1118);
                                            } else {
                                                if (i5 != 77) {
                                                }
                                                String strF1112 = f0(i2, i5, iT2, iT3, iT4);
                                                byte[] bArr1119 = new byte[iW];
                                                rd50Var.f(bArr1119, 0, iW);
                                                ku30Var = new ku30(strF1112, bArr1119);
                                            }
                                        } else if (i5 != 67) {
                                            if (i5 != 77) {
                                            }
                                            String strF1113 = f0(i2, i5, iT2, iT3, iT4);
                                            byte[] bArr11110 = new byte[iW];
                                            rd50Var.f(bArr11110, 0, iW);
                                            ku30Var = new ku30(strF1113, bArr11110);
                                        } else {
                                            if (i5 != 77) {
                                            }
                                            String strF1114 = f0(i2, i5, iT2, iT3, iT4);
                                            byte[] bArr11111 = new byte[iW];
                                            rd50Var.f(bArr11111, 0, iW);
                                            ku30Var = new ku30(strF1114, bArr11111);
                                        }
                                    } else {
                                        if (i5 != 65) {
                                        }
                                        iT = iT;
                                        if (i5 == 67) {
                                            if (i5 != 67) {
                                                if (i5 != 67) {
                                                    if (i5 != 77) {
                                                    }
                                                    String strF1115 = f0(i2, i5, iT2, iT3, iT4);
                                                    byte[] bArr11112 = new byte[iW];
                                                    rd50Var.f(bArr11112, 0, iW);
                                                    ku30Var = new ku30(strF1115, bArr11112);
                                                } else {
                                                    if (i5 != 77) {
                                                    }
                                                    String strF1116 = f0(i2, i5, iT2, iT3, iT4);
                                                    byte[] bArr11113 = new byte[iW];
                                                    rd50Var.f(bArr11113, 0, iW);
                                                    ku30Var = new ku30(strF1116, bArr11113);
                                                }
                                            } else if (i5 != 67) {
                                                if (i5 != 77) {
                                                }
                                                String strF1117 = f0(i2, i5, iT2, iT3, iT4);
                                                byte[] bArr11114 = new byte[iW];
                                                rd50Var.f(bArr11114, 0, iW);
                                                ku30Var = new ku30(strF1117, bArr11114);
                                            } else {
                                                if (i5 != 77) {
                                                }
                                                String strF1118 = f0(i2, i5, iT2, iT3, iT4);
                                                byte[] bArr11115 = new byte[iW];
                                                rd50Var.f(bArr11115, 0, iW);
                                                ku30Var = new ku30(strF1118, bArr11115);
                                            }
                                        } else if (i5 != 67) {
                                            if (i5 != 67) {
                                                if (i5 != 77) {
                                                }
                                                String strF1119 = f0(i2, i5, iT2, iT3, iT4);
                                                byte[] bArr11116 = new byte[iW];
                                                rd50Var.f(bArr11116, 0, iW);
                                                ku30Var = new ku30(strF1119, bArr11116);
                                            } else {
                                                if (i5 != 77) {
                                                }
                                                String strF11110 = f0(i2, i5, iT2, iT3, iT4);
                                                byte[] bArr11117 = new byte[iW];
                                                rd50Var.f(bArr11117, 0, iW);
                                                ku30Var = new ku30(strF11110, bArr11117);
                                            }
                                        } else if (i5 != 67) {
                                            if (i5 != 77) {
                                            }
                                            String strF11111 = f0(i2, i5, iT2, iT3, iT4);
                                            byte[] bArr11118 = new byte[iW];
                                            rd50Var.f(bArr11118, 0, iW);
                                            ku30Var = new ku30(strF11111, bArr11118);
                                        } else {
                                            if (i5 != 77) {
                                            }
                                            String strF11112 = f0(i2, i5, iT2, iT3, iT4);
                                            byte[] bArr11119 = new byte[iW];
                                            rd50Var.f(bArr11119, 0, iW);
                                            ku30Var = new ku30(strF11112, bArr11119);
                                        }
                                    }
                                }
                            } catch (Exception e6) {
                                e = e6;
                            } catch (OutOfMemoryError e7) {
                                e = e7;
                            }
                        }
                        str = "Id3Decoder";
                    }
                    ku30Var = null;
                    str = "Id3Decoder";
                }
                rd50Var.j(i7);
                pu30Var = ku30Var;
                e = null;
            } catch (Throwable th) {
                rd50Var.j(i7);
                throw th;
            }
        } catch (Exception e8) {
            e = e8;
            str = "Id3Decoder";
            rd50Var.j(i7);
            pu30Var = null;
            if (pu30Var == null) {
                uwm.U(str, "Failed to decode frame: id=" + f0(i2, iT, iT2, iT3, iT4) + ", frameSize=" + iW, e);
            }
            return pu30Var;
        } catch (OutOfMemoryError e9) {
            e = e9;
            str = "Id3Decoder";
            rd50Var.j(i7);
            pu30Var = null;
            if (pu30Var == null) {
                uwm.U(str, "Failed to decode frame: id=" + f0(i2, iT, iT2, iT3, iT4) + ", frameSize=" + iW, e);
            }
            return pu30Var;
        }
        if (pu30Var == null) {
            uwm.U(str, "Failed to decode frame: id=" + f0(i2, iT, iT2, iT3, iT4) + ", frameSize=" + iW, e);
        }
        return pu30Var;
    }

    public static final void j(o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1263612879);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            o7lVar2 = o7lVar;
            nn1.k(ut3.J0(o7lVar2, 0.0f, 72.0f, 0.0f, 0.0f, 13), wceVar, 0);
            nh60.i(null, wceVar, 0);
        } else {
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new uef(o7lVar2, i2, b2);
        }
    }

    public static final void k(dgf dgfVar, c4e c4eVar, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(887667963);
        int i3 = (wceVar.h(dgfVar) ? 4 : 2) | i2 | (wceVar.j(c4eVar) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            int iO = u84.O(280.0f, wceVar);
            int iO2 = u84.O(gn1.i, wceVar);
            tfg tfgVar = dgfVar.a;
            boolean zH = wceVar.h(tfgVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                tfgVar.getClass();
                List list = tfgVar.b;
                int iMin = Math.min(2, list.size() - 1);
                int iMax = Math.max(0, iMin - 1);
                int iMin2 = (Math.min(list.size() - 1, iMin + 1) - iMax) + 1;
                ArrayList arrayList = new ArrayList(iMin2);
                for (int i4 = 0; i4 < iMin2; i4++) {
                    arrayList.add(nw4.q(iO, iO2, ((vff) list.get(i4 + iMax)).b));
                }
                objO0 = isg.c0(arrayList);
                wceVar.R0(objO0);
            }
            tfg tfgVar2 = (tfg) objO0;
            boolean zH2 = wceVar.h(tfgVar);
            Object objO1 = wceVar.o0();
            if (zH2 || objO1 == pk5Var) {
                ArrayList arrayList2 = new ArrayList(jz4.q(10, tfgVar));
                Iterator it = tfgVar.b.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Long.valueOf(((vff) it.next()).a));
                }
                objO1 = arrayList2.toString();
                wceVar.R0(objO1);
            }
            baj.k((String) objO1, tfgVar2, szr.K(-606637740, wceVar, new zrd(o7lVar, (byte) 11)), szr.K(155243571, wceVar, new ydc((Object) dgfVar, (Object) c4eVar, (byte) 17)), wceVar, 3456);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zfc(dgfVar, c4eVar, o7lVar, i2, (byte) 4);
        }
    }

    public static final void l(nff nffVar, Function0 function0, rk5 rk5Var, int i2) {
        nff nffVar2;
        wce wceVar;
        pk5 pk5Var;
        int i3;
        nffVar.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-859719213);
        int i4 = (wceVar2.j(nffVar) ? 4 : 2) | i2 | (wceVar2.j(function0) ? 32 : 16);
        byte b2 = 18;
        if (wceVar2.t0(i4 & 1, (i4 & 19) != 18)) {
            uhl uhlVarD0 = ut3.d0(nffVar.h, wceVar2, 0);
            lnh lnhVar = (lnh) uhlVarD0.getValue();
            int i5 = i4 & 14;
            boolean z = i5 == 4 || wceVar2.j(nffVar);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (z || objO0 == pk5Var2) {
                pk5Var = pk5Var2;
                i3 = i5;
                rud rudVar = new rud(1, nffVar, nff.class, "onLocationSelectedFromDrawer", "onLocationSelectedFromDrawer-KMzVaKY(J)V", 0, (byte) 29);
                wceVar2.R0(rudVar);
                objO0 = rudVar;
            } else {
                i3 = i5;
                pk5Var = pk5Var2;
            }
            Function1 function1 = (Function1) ((dfh) objO0);
            boolean z2 = i3 == 4 || wceVar2.j(nffVar);
            Object objO1 = wceVar2.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new xef(1, nffVar, nff.class, "onSortSelected", "onSortSelected(Lcom/alltrails/guides/landing/ui/GuidesLandingSortOption;)V", 0, (byte) 0);
                wceVar2.R0(objO1);
            }
            wceVar = wceVar2;
            cb60.h(null, lnhVar, function1, (Function1) ((dfh) objO1), szr.K(282711927, wceVar2, new pk(nffVar, function0, uhlVarD0, (byte) 24)), wceVar, 24576);
        } else {
            nffVar2 = nffVar;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ydc(nffVar2, function0, i2, b2);
        }
    }

    public static final void m(lnh lnhVar, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function2 function6, c4e c4eVar, Function0 function7, rk5 rk5Var, int i2) {
        int i3;
        Function0 function8;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1163176285);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(lnhVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar.j(function4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            function8 = function5;
            i3 |= wceVar.j(function8) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        } else {
            function8 = function5;
        }
        if ((12582912 & i2) == 0) {
            i3 |= wceVar.j(function6) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= wceVar.j(c4eVar) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i3 |= wceVar.j(function7) ? 536870912 : 268435456;
        }
        if (wceVar.t0(i3 & 1, (i3 & 306783379) != 306783378)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarD);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            e1i e1iVarA = h1i.a(0, 0, wceVar, 3);
            Unit unit = Unit.a;
            boolean zH = wceVar.h(e1iVarA) | ((1879048192 & i3) == 536870912);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new c2f((Object) e1iVarA, (Object) function7, (Continuation) null, (byte) 7);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, unit, (Function2) objO0);
            int i4 = i3 >> 15;
            nie.j(function4, function8, null, null, false, wceVar, (i4 & SyslogConstants.LOG_ALERT) | (i4 & 14) | 24576, 12);
            int i5 = i3 & 14;
            qri.x(lnhVar, wceVar, i5);
            WeakHashMap weakHashMap = p530.x;
            gog gogVarJ = uq50.j(wsy.a(wceVar).e, wceVar);
            mx8 mx8Var = zfx.a;
            o7l o7lVarP = e78.p(l7lVar, new wef(e1iVarA, c19.d.d(wceVar), (byte) 0));
            int i6 = ((i3 & SyslogConstants.LOG_ALERT) == 32 ? (char) 1 : (char) 0) | (i5 == 4 ? (char) 1 : (char) 0) | ((234881024 & i3) == 67108864 ? 1 : 0) | ((i3 & 896) == 256 ? 1 : 0) | ((i3 & 29360128) == 8388608 ? (byte) 1 : (byte) 0);
            Object objO1 = wceVar.o0();
            if (i6 != 0 || objO1 == pk5Var) {
                tx4 tx4Var = new tx4(lnhVar, function2, function3, function1, function6, c4eVar, function0);
                wceVar.R0(tx4Var);
                objO1 = tx4Var;
            }
            p45.d(o7lVarP, e1iVarA, gogVarJ, null, null, null, false, null, (Function1) objO1, wceVar, 0, 504);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ssb(lnhVar, function0, function1, function2, function3, function4, function5, function6, c4eVar, function7, i2, (byte) 1);
        }
    }

    public static final void n(boolean z, Function1 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar;
        Object hn6Var;
        String str;
        boolean z2 = z;
        Function1 function2 = function1;
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1135077758);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.i(z2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.j(function2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 147) != 146)) {
            String strD0 = uq50.d0(wceVar2, R.string.custom_routes_smart_draw_toggle_title);
            String strD1 = uq50.d0(wceVar2, R.string.accessibility_custom_routes_smart_draw_toggle_onclicklabel);
            String strD2 = uq50.d0(wceVar2, R.string.accessibility_custom_routes_smart_draw_toggle_on);
            String strD3 = uq50.d0(wceVar2, R.string.accessibility_custom_routes_smart_draw_toggle_off);
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarG = phw.g(o7lVarE, y29.J);
            boolean zH = ((i3 & 14) == 4) | wceVar2.h(strD0) | wceVar2.h(strD2) | wceVar2.h(strD3) | wceVar2.h(strD1) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar2.o0();
            if (zH || objO0 == qk5.a) {
                hn6Var = new hn6((byte) 1, strD0, strD2, strD3, strD1, function2, z);
                str = strD0;
                function2 = function2;
                z2 = z;
                wceVar2.R0(hn6Var);
            } else {
                hn6Var = objO0;
                str = strD0;
            }
            wceVar = wceVar2;
            eo1.b(yhv.b(o7lVarG, (Function1) hn6Var), pwt.b(y29.o), py8.d.d(wceVar2), 0L, null, 12.0f, szr.K(1753137407, wceVar2, new sj7(str, z2, function2)), wceVar, 1572864, 24);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new tj7(z2, function2, o7lVar, i2, (byte) 0);
        }
    }

    public static final void o(int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(794274392);
        int i3 = i2 | (wceVar.j(function0) ? 4 : 2) | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            mx8 mx8Var = zfx.a;
            py8 py8Var = py8.d;
            long jD = py8Var.d(wceVar);
            owt owtVar = pwt.a;
            o7l o7lVarC = b.c(hzg.i(uq50.m(o7lVar, 2.0f, jD, owtVar), owtVar), false, null, null, function0, 15);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            ka3 ka3Var = jy9.g;
            fk3 fk3Var = fk3.a;
            l7l l7lVar = l7l.b;
            o7l o7lVarA = fk3Var.a(l7lVar, ka3Var);
            zfx.b.getClass();
            o7l o7lVarN = yg8.n(hzg.i(phw.n(ut3.F0(o7lVarA, y29.A), y29.J), owtVar), py8Var.d(wceVar), bb20.k);
            mok mokVarC2 = rj3.c(ka3Var, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarN);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            ofj ofjVar = ofj.p;
            o7l o7lVarA2 = fk3Var.a(l7lVar, ka3Var);
            mx8 mx8Var2 = mx8.a;
            ofjVar.o(gx8.f, "", o7lVarA2, m8g.Large, null, wceVar, 3120, 16);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ut(function0, o7lVar, i2, (byte) 3);
        }
    }

    public static final void p(String str, Function0 function0, rk5 rk5Var, int i2) {
        int i3;
        Function0 function1;
        String str2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1816709733);
        if ((i2 & 6) == 0) {
            i3 = i2 | (wceVar.h(str) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        int i4 = i3;
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(l7lVar, 0.0f, 24.0f, 1);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.guide);
            uiy uiyVar = uiy.Size100;
            mx8 mx8Var = zfx.a;
            vlfVar.I(bpyVar, null, null, l29.d, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
            o7l o7lVarC = phw.c(l7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.h, jy9.o, wceVar, 6);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarC);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            str2 = str;
            vlfVar.y(new apy(str2), null, null, null, riy.Size300, null, null, 2, 0, null, wceVar, 12607488, 0, 878);
            function1 = function0;
            e(function1, wceVar, (i4 >> 3) & 14);
            wceVar.w(true);
        } else {
            function1 = function0;
            str2 = str;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jic(str2, function1, i2, (byte) 0);
        }
    }

    public static final void q(rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(794137860);
        if (wceVar.t0(i2 & 1, i2 != 0)) {
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.sights_section_up_next);
            tbi tbiVar = p80.a;
            riy riyVar = riy.Size300;
            Boolean bool = Boolean.TRUE;
            tbi tbiVar2 = tbi.d;
            vlfVar.y(bpyVar, null, null, null, riyVar, null, tbiVar, 0, 0, bool, wceVar, 805330944, 0, 430);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kb(i2, (byte) 3);
        }
    }

    public static final void r(hv10 hv10Var, float f2, float f3, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar;
        hv10 hv10Var2 = hv10Var;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(2093133492);
        int i3 = i2 | (wceVar2.j(hv10Var2) ? 4 : 2) | (wceVar2.e(f2) ? 32 : 16) | (wceVar2.e(f3) ? 256 : 128) | (wceVar2.h(o7lVar) ? 2048 : 1024);
        if (wceVar2.t0(i3 & 1, (i3 & 1171) != 1170)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            ia3 ia3Var = jy9.p;
            x05 x05VarA = v05.a(new j42(f3, true, new b31((byte) 25)), ia3Var, wceVar2, 48);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar2, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var4);
            l7l l7lVar = l7l.b;
            oo3.h(hv10Var2.a, "User Details Null State Image", phw.h(phw.e(l7lVar, 1.0f), 160.0f, 166.0f), null, null, 0.0f, null, wceVar2, 440, SyslogConstants.LOG_CLOCK);
            x05 x05VarA2 = v05.a(al6.d, ia3Var, wceVar2, 48);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, l7lVar);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA2, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            hv10Var2 = hv10Var;
            vlfVar.y(hv10Var2.b, ut3.H0(l7lVar, f2, 0.0f, 2), new uhy(3), null, riy.Size300, null, null, 0, 0, null, wceVar2, 24576, 0, 1000);
            bpy bpyVar = hv10Var2.c;
            uiy uiyVar = uiy.Size200;
            mx8 mx8Var = zfx.a;
            o29 o29Var = o29.d;
            zfx.b.getClass();
            vlfVar.I(bpyVar, ut3.J0(l7lVar, f2, y29.C, f2, 0.0f, 8), new uhy(3), o29Var, uiyVar, 0, 0, null, null, null, wceVar2, 24576, 0, 992);
            wceVar = wceVar2;
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fo3(hv10Var2, f2, f3, o7lVar, i2);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void s(tfg tfgVar, cso csoVar, float f2, final float f3, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        o7l o7lVar2;
        wce wceVar;
        boolean z;
        Object obj;
        Object co3Var;
        final tfg tfgVar2 = tfgVar;
        final cso csoVar2 = csoVar;
        final float f4 = f2;
        List list = tfgVar2.b;
        py8 py8Var = py8.d;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1465039578);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(tfgVar2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.h(csoVar2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.h(py8Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar2.e(f4) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar2.e(f3) ? 16384 : 8192;
        }
        int i4 = 196608 | i3;
        if (wceVar2.t0(i4 & 1, (74899 & i4) != 74898)) {
            mx8 mx8Var = zfx.a;
            ey8.d.d(wceVar2);
            int size = list.size();
            boolean zF = wceVar2.f(size);
            Object objO0 = wceVar2.o0();
            Object obj2 = qk5.a;
            Object obj3 = objO0;
            if (zF || objO0 == obj2) {
                Object iebVar = new ieb(size);
                wceVar2.R0(iebVar);
                obj3 = iebVar;
            }
            h0p h0pVarB = k0p.b(0, 6, 2, wceVar2, (Function0) obj3);
            Object objO1 = wceVar2.o0();
            Object obj4 = objO1;
            if (objO1 == obj2) {
                Object snapshotStateList = new SnapshotStateList();
                wceVar2.R0(snapshotStateList);
                obj4 = snapshotStateList;
            }
            SnapshotStateList snapshotStateList2 = (SnapshotStateList) obj4;
            Unit unit = Unit.a;
            boolean zF2 = wceVar2.f(size);
            Object objO2 = wceVar2.o0();
            Continuation continuation = null;
            if (zF2 || objO2 == obj2) {
                z = false;
                Object go3Var = new go3(snapshotStateList2, size, continuation, false ? 1 : 0);
                wceVar2.R0(go3Var);
                obj = go3Var;
            } else {
                z = false;
                obj = objO2;
            }
            isg.k(wceVar2, unit, (Function2) obj);
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, z);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarE);
            jk5.j0.getClass();
            Function0 function0 = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(function0);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, mokVarC, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            Object objO3 = wceVar2.o0();
            Object obj5 = objO3;
            if (objO3 == obj2) {
                Object objB = androidx.compose.runtime.b.b(0);
                wceVar2.R0(objB);
                obj5 = objB;
            }
            hqw hqwVar = (hqw) obj5;
            boolean z2 = ((i4 & SyslogConstants.LOG_ALERT) == 32) | ((i4 & 14) == 4) | ((57344 & i4) == 16384) | ((i4 & 7168) == 2048);
            Object objO4 = wceVar2.o0();
            if (z2 || objO4 == obj2) {
                tfgVar2 = tfgVar;
                co3Var = new co3(tfgVar2, snapshotStateList2, csoVar2, f3, f4, hqwVar);
                csoVar2 = csoVar2;
                f4 = f4;
                wceVar2.R0(co3Var);
            } else {
                co3Var = objO4;
                tfgVar2 = tfgVar;
            }
            jq6.k(null, (Function2) co3Var, wceVar2, 0, 1);
            o7l o7lVarG = phw.g(l7lVar, ((j39) wceVar2.n(lm5.h)).p0(hqwVar.g()));
            long j2 = py8Var.a(wceVar2, (i4 >> 6) & 14).a;
            zfx.b.getClass();
            ln1.c(h0pVarB, yg8.n(o7lVarG, j2, pwt.b(y29.m)), null, null, 0, 0.0f, null, null, false, null, null, null, null, szr.K(-548656205, wceVar2, new a4e() { // from class: do3
                @Override // defpackage.a4e
                public final Object invoke(Object obj6, Object obj7, Object obj8, Object obj9) {
                    int iIntValue = ((Integer) obj7).intValue();
                    rk5 rk5Var2 = (rk5) obj8;
                    int iIntValue2 = ((Integer) obj9).intValue();
                    ((wzo) obj6).getClass();
                    if ((iIntValue2 & 48) == 0) {
                        iIntValue2 |= ((wce) rk5Var2).f(iIntValue) ? 32 : 16;
                    }
                    wce wceVar3 = (wce) rk5Var2;
                    if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                        ta20.r((hv10) tfgVar2.b.get(iIntValue), f3, f4, ut3.E0(l7l.b, csoVar2), wceVar3, 8);
                    } else {
                        wceVar3.w0();
                    }
                    return Unit.a;
                }
            }), wceVar2, 0, 24576, 16380);
            wce wceVar3 = wceVar2;
            if (list.size() > 1) {
                wceVar3.F0(-1310438057);
                ofj.v.k(h0pVarB, ut3.F0(fk3.a.a(l7lVar, jy9.j), y29.E), 0, dzo.a, null, 0.0f, 0.0f, wceVar3, 3072, 116);
                wceVar3.w(false);
            } else {
                wceVar3.F0(-1310160018);
                wceVar3.w(false);
            }
            wceVar3.w(true);
            o7lVar2 = l7lVar;
            wceVar = wceVar3;
        } else {
            wce wceVar4 = wceVar2;
            wceVar4.w0();
            o7lVar2 = o7lVar;
            wceVar = wceVar4;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new eo3(tfgVar2, csoVar2, f4, f3, o7lVar2, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x00c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00cc A[Catch: r3h -> 0x01c0, TryCatch #8 {r3h -> 0x01c0, blocks: (B:37:0x00c7, B:38:0x00c9, B:39:0x00cc, B:57:0x011c, B:40:0x00d5), top: B:122:0x00c7 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d5 A[Catch: r3h -> 0x01c0, TRY_LEAVE, TryCatch #8 {r3h -> 0x01c0, blocks: (B:37:0x00c7, B:38:0x00c9, B:39:0x00cc, B:57:0x011c, B:40:0x00d5), top: B:122:0x00c7 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e1 A[Catch: r3h -> 0x01ba, TRY_ENTER, TRY_LEAVE, TryCatch #0 {r3h -> 0x01ba, blocks: (B:35:0x00c3, B:42:0x00e1, B:56:0x010b, B:58:0x0121, B:62:0x0136, B:66:0x013e), top: B:107:0x00c3 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:53:0x0106 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0108  */
    /* JADX WARN: Code duplicated, block: B:55:0x010a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0133  */
    /* JADX WARN: Code duplicated, block: B:61:0x0135  */
    /* JADX WARN: Code duplicated, block: B:64:0x0139  */
    /* JADX WARN: Code duplicated, block: B:65:0x013c  */
    /* JADX WARN: Code duplicated, block: B:75:0x018e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x018e -> B:18:0x0060). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object t(defpackage.u0i r28, int r29, int r30, int r31, defpackage.j39 r32, defpackage.yk6 r33) {
        /*
            Method dump skipped, instruction units count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta20.t(u0i, int, int, int, j39, yk6):java.lang.Object");
    }

    public static final boolean u(boolean z, u0i u0iVar, int i2, int i3) {
        if (z) {
            if (u0iVar.c() > i2) {
                return true;
            }
            return u0iVar.c() == i2 && u0iVar.d() > i3;
        }
        if (u0iVar.c() < i2) {
            return true;
        }
        return u0iVar.c() == i2 && u0iVar.d() < i3;
    }

    public static final agb v(bgb bgbVar) {
        bgbVar.getClass();
        if (bgbVar instanceof agb) {
            return (agb) bgbVar;
        }
        return null;
    }

    public static void w() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        k530.l("You must call this method on the main thread");
    }

    public static final Object x(ipr iprVar, lwx lwxVar) {
        j6l j6lVar = j6l.FIRST;
        d74 d74Var = new d74(1, ozg.b(lwxVar));
        d74Var.q();
        dj6[] dj6VarArr = c0s.a;
        if (dj6VarArr.length > 0) {
            dj6 dj6Var = dj6VarArr[0];
            throw null;
        }
        jx2 jx2Var = new jx2();
        jx2Var.f = d74Var;
        jx2Var.g = j6lVar;
        iprVar.b(jx2Var);
        Object objO = d74Var.o();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objO;
    }

    public static boolean y(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static int z(int i2, int i3) {
        long j2 = ((long) i2) + ((long) i3);
        int i4 = (int) j2;
        if (j2 == ((long) i4)) {
            return i4;
        }
        throw new ArithmeticException(fbu.e(i2, i3, "overflow: checkedAdd(", ", ", ")"));
    }
}
