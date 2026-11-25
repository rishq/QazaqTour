package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class fcj {
    public static final String d;
    public static final vbj e;
    public final mcw a;
    public final vlf b;
    public final String c;

    static {
        String canonicalName = fcj.class.getCanonicalName();
        canonicalName.getClass();
        int iV = StringsKt.V(canonicalName, ".", 0, 6);
        d = iV == -1 ? "" : canonicalName.substring(0, iV);
        e = new vbj("NO_LOCKS", hct.f);
    }

    public fcj(String str) {
        this(str, new un8((Object) new ReentrantLock(), (byte) 2));
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    public static /* synthetic */ void a(int i) {
        String str = (i == 10 || i == 13 || i == 20 || i == 37) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 10 || i == 13 || i == 20 || i == 37) ? 2 : 3];
        if (i == 1 || i == 3 || i == 5) {
            objArr[0] = "exceptionHandlingStrategy";
        } else if (i != 6) {
            switch (i) {
                case 8:
                    objArr[0] = "exceptionHandlingStrategy";
                    break;
                case 9:
                case 11:
                case 14:
                case 16:
                case 19:
                case 21:
                    objArr[0] = "compute";
                    break;
                case 10:
                case 13:
                case 20:
                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
                    break;
                case 12:
                case 17:
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                    objArr[0] = "onRecursiveCall";
                    break;
                case 15:
                case 18:
                case 22:
                    objArr[0] = b40.PRESENTATION_TYPE_MAP;
                    break;
                case 23:
                case 24:
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                case 30:
                case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                case 32:
                case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                    objArr[0] = "computable";
                    break;
                case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                    objArr[0] = "postCompute";
                    break;
                case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                    objArr[0] = "source";
                    break;
                case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                    objArr[0] = "throwable";
                    break;
                default:
                    objArr[0] = "debugText";
                    break;
            }
        } else {
            objArr[0] = "lock";
        }
        if (i == 10 || i == 13) {
            objArr[1] = "createMemoizedFunction";
        } else if (i == 20) {
            objArr[1] = "createMemoizedFunctionWithNullableValues";
        } else if (i != 37) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
        } else {
            objArr[1] = "sanitizeStackTrace";
        }
        switch (i) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "<init>";
                break;
            case 7:
            case 8:
                objArr[2] = "replaceExceptionHandling";
                break;
            case 9:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createMemoizedFunction";
                break;
            case 10:
            case 13:
            case 20:
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                break;
            case 19:
            case 21:
            case 22:
                objArr[2] = "createMemoizedFunctionWithNullableValues";
                break;
            case 23:
            case 24:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                objArr[2] = "createLazyValue";
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                objArr[2] = "createRecursionTolerantLazyValue";
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                objArr[2] = "createLazyValueWithPostCompute";
                break;
            case 30:
                objArr[2] = "createNullableLazyValue";
                break;
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                objArr[2] = "createRecursionTolerantNullableLazyValue";
                break;
            case 32:
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                objArr[2] = "createNullableLazyValueWithPostCompute";
                break;
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                objArr[2] = "compute";
                break;
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                objArr[2] = "recursionDetectedDefault";
                break;
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                objArr[2] = "sanitizeStackTrace";
                break;
            default:
                objArr[2] = "createWithExceptionHandling";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 10 && i != 13 && i != 20 && i != 37) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static void e(AssertionError assertionError) {
        StackTraceElement[] stackTrace = assertionError.getStackTrace();
        int length = stackTrace.length;
        int i = 0;
        while (i < length) {
            if (!stackTrace[i].getClassName().startsWith(d)) {
                List listSubList = Arrays.asList(stackTrace).subList(i, length);
                assertionError.setStackTrace((StackTraceElement[]) listSubList.toArray(new StackTraceElement[listSubList.size()]));
            }
            i++;
        }
        i = -1;
        List listSubList2 = Arrays.asList(stackTrace).subList(i, length);
        assertionError.setStackTrace((StackTraceElement[]) listSubList2.toArray(new StackTraceElement[listSubList2.size()]));
    }

    public final ybj b(Function1 function1) {
        return new ybj(this, new ConcurrentHashMap(3, 1.0f, 2), function1, (byte) 1);
    }

    public final ccj c(Function1 function1) {
        return new ccj(this, new ConcurrentHashMap(3, 1.0f, 2), function1);
    }

    public ecj d(Object obj, String str) {
        StringBuilder sbV = d6e.v("Recursion detected ", str);
        sbV.append(obj == null ? "" : rr4.j(obj, "on input: "));
        sbV.append(" under ");
        sbV.append(this);
        AssertionError assertionError = new AssertionError(sbV.toString());
        e(assertionError);
        throw assertionError;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(" (");
        return u.p(sb, this.c, ")");
    }

    public fcj(String str, mcw mcwVar) {
        vlf vlfVar = vlf.m;
        this.a = mcwVar;
        this.b = vlfVar;
        this.c = str;
    }
}
