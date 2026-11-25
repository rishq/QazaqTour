package com.google.android.filament.utils;

import ch.qos.logback.core.CoreConstants;
import defpackage.e610;
import defpackage.f610;
import defpackage.k530;
import defpackage.t610;
import defpackage.u610;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.CharsKt;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b.\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087@\u0018\u0000 d2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001dB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0005J\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\bJ\r\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\"\u001a\u00020\u001f¢\u0006\u0004\b \u0010!J\r\u0010$\u001a\u00020\u001f¢\u0006\u0004\b#\u0010!J\r\u0010&\u001a\u00020\u001f¢\u0006\u0004\b%\u0010!J\r\u0010(\u001a\u00020\u001f¢\u0006\u0004\b'\u0010!J\r\u0010*\u001a\u00020\u001f¢\u0006\u0004\b)\u0010!J\u0015\u0010.\u001a\u00020\u00002\u0006\u0010+\u001a\u00020\u0000¢\u0006\u0004\b,\u0010-J\r\u00100\u001a\u00020\u0000¢\u0006\u0004\b/\u0010\u0005J\r\u00102\u001a\u00020\u0000¢\u0006\u0004\b1\u0010\u0005J\u0015\u00105\u001a\u00020\u00002\u0006\u00103\u001a\u00020\u0000¢\u0006\u0004\b4\u0010-J\r\u00107\u001a\u00020\u0006¢\u0006\u0004\b6\u0010\bJ\r\u00109\u001a\u00020\u0013¢\u0006\u0004\b8\u0010\u0015J\u0010\u0010;\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b:\u0010\u0005J\u0010\u0010=\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b<\u0010\u0005J\u0018\u0010@\u001a\u00020\u00002\u0006\u0010>\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b?\u0010-J\u0018\u0010B\u001a\u00020\u00002\u0006\u0010>\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\bA\u0010-J\u0018\u0010D\u001a\u00020\u00002\u0006\u0010>\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\bC\u0010-J\u0018\u0010F\u001a\u00020\u00002\u0006\u0010>\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\bE\u0010-J\u0010\u0010H\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\bG\u0010\u0005J\u0010\u0010J\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\bI\u0010\u0005J\u0018\u0010M\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\bK\u0010LJ\u000f\u0010Q\u001a\u00020NH\u0016¢\u0006\u0004\bO\u0010PJ\r\u0010S\u001a\u00020N¢\u0006\u0004\bR\u0010PJ\u0010\u0010U\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\bT\u0010\bJ\u001a\u0010Y\u001a\u00020\u001f2\b\u0010>\u001a\u0004\u0018\u00010VHÖ\u0003¢\u0006\u0004\bW\u0010XR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010ZR\u0011\u0010+\u001a\u00020\u00008F¢\u0006\u0006\u001a\u0004\b[\u0010\u0005R\u0011\u0010]\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\\\u0010\bR\u0011\u0010_\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b^\u0010\bR\u0011\u0010a\u001a\u00020\u00008F¢\u0006\u0006\u001a\u0004\b`\u0010\u0005R\u0011\u0010c\u001a\u00020\u00008F¢\u0006\u0006\u001a\u0004\bb\u0010\u0005\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006e"}, d2 = {"Lcom/google/android/filament/utils/Half;", "", "Lu610;", "v", "constructor-impl", "(S)S", "", "toBits-impl", "(S)I", "toBits", "", "toByte-impl", "(S)B", "toByte", "", "toShort-impl", "toShort", "toInt-impl", "toInt", "", "toLong-impl", "(S)J", "toLong", "", "toFloat-impl", "(S)F", "toFloat", "", "toDouble-impl", "(S)D", "toDouble", "", "isNaN-impl", "(S)Z", "isNaN", "isInfinite-impl", "isInfinite", "isFinite-impl", "isFinite", "isZero-impl", "isZero", "isNormalized-impl", "isNormalized", "sign", "withSign-5SPjhV8", "(SS)S", "withSign", "nextUp-SjiOe_E", "nextUp", "nextDown-SjiOe_E", "nextDown", "to", "nextTowards-5SPjhV8", "nextTowards", "roundToInt-impl", "roundToInt", "roundToLong-impl", "roundToLong", "unaryMinus-SjiOe_E", "unaryMinus", "unaryPlus-SjiOe_E", "unaryPlus", "other", "plus-5SPjhV8", "plus", "minus-5SPjhV8", "minus", "times-5SPjhV8", "times", "div-5SPjhV8", "div", "inc-SjiOe_E", "inc", "dec-SjiOe_E", "dec", "compareTo-FqSqZzs", "(SS)I", "compareTo", "", "toString-impl", "(S)Ljava/lang/String;", "toString", "toHexString-impl", "toHexString", "hashCode-impl", "hashCode", "", "equals-impl", "(SLjava/lang/Object;)Z", "equals", "S", "getSign-SjiOe_E", "getExponent-impl", "exponent", "getSignificand-impl", "significand", "getAbsoluteValue-SjiOe_E", "absoluteValue", "getUlp-SjiOe_E", "ulp", "Companion", "filament-utils-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Half implements Comparable<Half> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final short EPSILON;
    private static final short LOWEST_VALUE;
    public static final int MAX_EXPONENT = 15;
    private static final short MAX_VALUE;
    public static final int MIN_EXPONENT = -14;
    private static final short MIN_NORMAL;
    private static final short MIN_VALUE;
    private static final short NEGATIVE_INFINITY;
    private static final short NEGATIVE_ZERO;
    private static final short NaN;
    private static final short POSITIVE_INFINITY;
    private static final short POSITIVE_ZERO;
    public static final int SIZE = 16;
    private final short v;

    static {
        t610 t610Var = u610.c;
        EPSILON = m91constructorimpl((short) 5120);
        LOWEST_VALUE = m91constructorimpl((short) -1025);
        MAX_VALUE = m91constructorimpl((short) 31743);
        MIN_NORMAL = m91constructorimpl((short) 1024);
        MIN_VALUE = m91constructorimpl((short) 1);
        NaN = m91constructorimpl((short) 32256);
        NEGATIVE_INFINITY = m91constructorimpl((short) -1024);
        NEGATIVE_ZERO = m91constructorimpl(Short.MIN_VALUE);
        POSITIVE_INFINITY = m91constructorimpl((short) 31744);
        POSITIVE_ZERO = m91constructorimpl((short) 0);
    }

    private /* synthetic */ Half(short s) {
        this.v = s;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Half m89boximpl(short s) {
        return new Half(s);
    }

    /* JADX INFO: renamed from: compareTo-FqSqZzs, reason: not valid java name */
    public static int m90compareToFqSqZzs(short s, short s2) {
        if ((s & Short.MAX_VALUE) > 31744) {
            s = 32256;
        }
        if ((s2 & Short.MAX_VALUE) > 31744) {
            s2 = 32256;
        }
        if (s == s2) {
            return 0;
        }
        int i = s >> 15;
        int i2 = (s ^ ((32768 - i) | 32768)) + i;
        int i3 = s2 >> 15;
        return i2 < (s2 ^ (32768 | (32768 - i3))) + i3 ? -1 : 1;
    }

    /* JADX INFO: renamed from: dec-SjiOe_E, reason: not valid java name */
    public static final short m92decSjiOe_E(short s) {
        t610 t610Var = u610.c;
        return m112plus5SPjhV8(s, m91constructorimpl((short) -17408));
    }

    /* JADX INFO: renamed from: div-5SPjhV8, reason: not valid java name */
    public static final short m93div5SPjhV8(short s, short s2) {
        int iM116toBitsimpl = m116toBitsimpl(s);
        int iM116toBitsimpl2 = m116toBitsimpl(s2);
        int i = (iM116toBitsimpl ^ iM116toBitsimpl2) & 32768;
        int i2 = iM116toBitsimpl & 32767;
        int i3 = 32767;
        int i4 = iM116toBitsimpl2 & 32767;
        if (i2 >= 31744 || i4 >= 31744) {
            if (i2 > 31744 || i4 > 31744) {
                if ((iM116toBitsimpl & 32767) <= 31744) {
                    i2 = i4;
                }
                i3 = i2 | 512;
            } else if (i2 != i4) {
                i3 = i | (i2 == 31744 ? 31744 : 0);
            }
            t610 t610Var = u610.c;
            return m91constructorimpl((short) i3);
        }
        if (i2 == 0) {
            if (i4 == 0) {
                i = 32767;
            }
            t610 t610Var2 = u610.c;
            return m91constructorimpl((short) i);
        }
        if (i4 == 0) {
            t610 t610Var3 = u610.c;
            return m91constructorimpl((short) (i | 31744));
        }
        int i5 = 14;
        while (i2 < 1024) {
            i2 <<= 1;
            i5--;
        }
        while (i4 < 1024) {
            i4 <<= 1;
            i5++;
        }
        int i6 = (i2 & 1023) | 1024;
        e610 e610Var = f610.c;
        int i7 = 1024 | (i4 & 1023);
        int i8 = Integer.compareUnsigned(i6, i7) < 0 ? 1 : 0;
        int i9 = (((i2 >> 10) - (i4 >> 10)) - i8) + i5;
        if (i9 > 29) {
            t610 t610Var4 = u610.c;
            return m91constructorimpl((short) (i | 31744));
        }
        if (i9 < -11) {
            t610 t610Var5 = u610.c;
            return m91constructorimpl((short) i);
        }
        int i10 = i6 << (i8 + 12);
        int i11 = i7 << 1;
        return HalfKt.m253fixedToHalfyOCu0fQ(i, i9, Integer.divideUnsigned(i10, i11), Integer.remainderUnsigned(i10, i11) != 0 ? 1 : 0, 11);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m94equalsimpl(short s, Object obj) {
        return (obj instanceof Half) && s == ((Half) obj).getV();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m95equalsimpl0(short s, short s2) {
        t610 t610Var = u610.c;
        return s == s2;
    }

    /* JADX INFO: renamed from: getAbsoluteValue-SjiOe_E, reason: not valid java name */
    public static final short m96getAbsoluteValueSjiOe_E(short s) {
        t610 t610Var = u610.c;
        return m91constructorimpl((short) (s & Short.MAX_VALUE));
    }

    /* JADX INFO: renamed from: getExponent-impl, reason: not valid java name */
    public static final int m97getExponentimpl(short s) {
        return (((s & 65535) >>> 10) & 31) - 15;
    }

    /* JADX INFO: renamed from: getSign-SjiOe_E, reason: not valid java name */
    public static final short m98getSignSjiOe_E(short s) {
        int i = s & Short.MAX_VALUE;
        if (i > 31744) {
            return NaN;
        }
        if (i == 0) {
            return POSITIVE_ZERO;
        }
        return HalfKt.Half((s & Short.MIN_VALUE) != 0 ? -1.0f : 1.0f);
    }

    /* JADX INFO: renamed from: getSignificand-impl, reason: not valid java name */
    public static final int m99getSignificandimpl(short s) {
        return s & 1023;
    }

    /* JADX INFO: renamed from: getUlp-SjiOe_E, reason: not valid java name */
    public static final short m100getUlpSjiOe_E(short s) {
        if (m105isNaNimpl(s)) {
            return NaN;
        }
        if (m104isInfiniteimpl(s)) {
            return POSITIVE_INFINITY;
        }
        if ((s & Short.MAX_VALUE) == 31743) {
            t610 t610Var = u610.c;
            return m91constructorimpl((short) 19456);
        }
        short sM96getAbsoluteValueSjiOe_E = m96getAbsoluteValueSjiOe_E(s);
        return m108minus5SPjhV8(m111nextUpSjiOe_E(sM96getAbsoluteValueSjiOe_E), sM96getAbsoluteValueSjiOe_E);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m101hashCodeimpl(short s) {
        t610 t610Var = u610.c;
        return Short.hashCode(s);
    }

    /* JADX INFO: renamed from: inc-SjiOe_E, reason: not valid java name */
    public static final short m102incSjiOe_E(short s) {
        t610 t610Var = u610.c;
        return m112plus5SPjhV8(s, m91constructorimpl((short) 15360));
    }

    /* JADX INFO: renamed from: isFinite-impl, reason: not valid java name */
    public static final boolean m103isFiniteimpl(short s) {
        return (s & 31744) != 31744;
    }

    /* JADX INFO: renamed from: isInfinite-impl, reason: not valid java name */
    public static final boolean m104isInfiniteimpl(short s) {
        return (s & Short.MAX_VALUE) == 31744;
    }

    /* JADX INFO: renamed from: isNaN-impl, reason: not valid java name */
    public static final boolean m105isNaNimpl(short s) {
        return (s & Short.MAX_VALUE) > 31744;
    }

    /* JADX INFO: renamed from: isNormalized-impl, reason: not valid java name */
    public static final boolean m106isNormalizedimpl(short s) {
        int i = s & 31744;
        return (i == 0 || i == 31744) ? false : true;
    }

    /* JADX INFO: renamed from: isZero-impl, reason: not valid java name */
    public static final boolean m107isZeroimpl(short s) {
        return (s & Short.MAX_VALUE) == 0;
    }

    /* JADX INFO: renamed from: minus-5SPjhV8, reason: not valid java name */
    public static final short m108minus5SPjhV8(short s, short s2) {
        return m112plus5SPjhV8(s, m125unaryMinusSjiOe_E(s2));
    }

    /* JADX INFO: renamed from: nextDown-SjiOe_E, reason: not valid java name */
    public static final short m109nextDownSjiOe_E(short s) {
        if (m105isNaNimpl(s) || s == NEGATIVE_INFINITY) {
            return s;
        }
        if (m107isZeroimpl(s)) {
            return m125unaryMinusSjiOe_E(MIN_VALUE);
        }
        short sM116toBitsimpl = (short) (m116toBitsimpl(s) + ((s & Short.MIN_VALUE) == 0 ? -1 : 1));
        t610 t610Var = u610.c;
        return m91constructorimpl(sM116toBitsimpl);
    }

    /* JADX INFO: renamed from: nextTowards-5SPjhV8, reason: not valid java name */
    public static final short m110nextTowards5SPjhV8(short s, short s2) {
        if (m105isNaNimpl(s) || m105isNaNimpl(s2)) {
            return NaN;
        }
        if (m95equalsimpl0(s2, s)) {
            return s;
        }
        return m90compareToFqSqZzs(s2, s) > 0 ? m111nextUpSjiOe_E(s) : m109nextDownSjiOe_E(s);
    }

    /* JADX INFO: renamed from: nextUp-SjiOe_E, reason: not valid java name */
    public static final short m111nextUpSjiOe_E(short s) {
        if (m105isNaNimpl(s) || s == POSITIVE_INFINITY) {
            return s;
        }
        if (m107isZeroimpl(s)) {
            return MIN_VALUE;
        }
        short sM116toBitsimpl = (short) (m116toBitsimpl(s) + ((s & Short.MIN_VALUE) == 0 ? 1 : -1));
        t610 t610Var = u610.c;
        return m91constructorimpl(sM116toBitsimpl);
    }

    /* JADX INFO: renamed from: plus-5SPjhV8, reason: not valid java name */
    public static final short m112plus5SPjhV8(short s, short s2) {
        int i;
        int i2;
        int iM116toBitsimpl = m116toBitsimpl(s);
        int iM116toBitsimpl2 = m116toBitsimpl(s2);
        boolean z = ((iM116toBitsimpl ^ iM116toBitsimpl2) & 32768) != 0;
        int i3 = iM116toBitsimpl & 32767;
        int i4 = iM116toBitsimpl2 & 32767;
        if (i3 >= 31744 || i4 >= 31744) {
            if (i3 > 31744 || i4 > 31744) {
                if ((iM116toBitsimpl & 32767) <= 31744) {
                    i3 = i4;
                }
                iM116toBitsimpl = i3 | 512;
            } else if (i4 == 31744) {
                iM116toBitsimpl = (z && i3 == 31744) ? 32767 : iM116toBitsimpl2;
            }
            t610 t610Var = u610.c;
            return m91constructorimpl((short) iM116toBitsimpl);
        }
        if (i3 == 0) {
            if (i4 != 0) {
                return s2;
            }
            t610 t610Var2 = u610.c;
            return m91constructorimpl((short) (iM116toBitsimpl & iM116toBitsimpl2));
        }
        if (i4 == 0) {
            return s;
        }
        if (z && i4 > i3) {
            iM116toBitsimpl = iM116toBitsimpl2;
        }
        int i5 = iM116toBitsimpl & 32768;
        if (i4 > i3) {
            i4 = i3;
            i3 = i4;
        }
        int i6 = (i3 >> 10) + (i3 <= 1023 ? 1 : 0);
        int i7 = (i6 - (i4 >> 10)) - (i4 <= 1023 ? 1 : 0);
        int i8 = ((i3 & 1023) | ((i3 > 1023 ? 1 : 0) << 10)) << 3;
        if (i7 < 13) {
            int i9 = (((i4 > 1023 ? 1 : 0) << 10) | (i4 & 1023)) << 3;
            i = ((i9 & ((1 << i7) - 1)) != 0 ? 1 : 0) | (i9 >> i7);
        } else {
            i = 1;
        }
        if (z) {
            i2 = i8 - i;
            if (i2 == 0) {
                return POSITIVE_ZERO;
            }
            while (i2 < 8192 && i6 > 1) {
                i2 <<= 1;
                i6--;
            }
        } else {
            int i10 = i8 + i;
            int i11 = i10 >> 14;
            i6 += i11;
            if (i6 > 30) {
                t610 t610Var3 = u610.c;
                return m91constructorimpl((short) (i5 | 31744));
            }
            i2 = (i10 >> i11) | (i11 & i10);
        }
        int i12 = i5 + ((i6 - 1) << 10) + (i2 >> 3);
        short s3 = (short) (i12 + ((i2 >> 2) & 1 & (((i2 & 3) != 0 ? 1 : 0) | i12)));
        t610 t610Var4 = u610.c;
        return m91constructorimpl(s3);
    }

    /* JADX INFO: renamed from: roundToInt-impl, reason: not valid java name */
    public static final int m113roundToIntimpl(short s) {
        if (!m105isNaNimpl(s)) {
            return m121toIntimpl(HalfKt.m258roundFqSqZzs(s));
        }
        k530.l("Cannot round NaN value.");
        return 0;
    }

    /* JADX INFO: renamed from: roundToLong-impl, reason: not valid java name */
    public static final long m114roundToLongimpl(short s) {
        if (!m105isNaNimpl(s)) {
            return m122toLongimpl(HalfKt.m258roundFqSqZzs(s));
        }
        k530.l("Cannot round NaN value.");
        return 0L;
    }

    /* JADX INFO: renamed from: times-5SPjhV8, reason: not valid java name */
    public static final short m115times5SPjhV8(short s, short s2) {
        int iM116toBitsimpl = m116toBitsimpl(s);
        int iM116toBitsimpl2 = m116toBitsimpl(s2);
        int i = (iM116toBitsimpl ^ iM116toBitsimpl2) & 32768;
        int i2 = iM116toBitsimpl & 32767;
        int i3 = 32767;
        int i4 = iM116toBitsimpl2 & 32767;
        if (i2 >= 31744 || i4 >= 31744) {
            if (i2 > 31744 || i4 > 31744) {
                if ((iM116toBitsimpl & 32767) <= 31744) {
                    i2 = i4;
                }
                i3 = i2 | 512;
            } else if ((i2 != 31744 || i4 != 0) && (i4 != 31744 || i2 != 0)) {
                i3 = i | 31744;
            }
            t610 t610Var = u610.c;
            return m91constructorimpl((short) i3);
        }
        if (i2 == 0 || i4 == 0) {
            t610 t610Var2 = u610.c;
            return m91constructorimpl((short) i);
        }
        int i5 = -16;
        while (i2 < 1024) {
            i2 <<= 1;
            i5--;
        }
        while (i4 < 1024) {
            i4 <<= 1;
            i5--;
        }
        e610 e610Var = f610.c;
        int i6 = ((i2 & 1023) | 1024) * (1024 | (i4 & 1023));
        int i7 = i6 >>> 21;
        int i8 = (i2 >> 10) + (i4 >> 10) + i7 + i5;
        if (i8 > 29) {
            t610 t610Var3 = u610.c;
            return m91constructorimpl((short) (i | 31744));
        }
        if (i8 >= -11) {
            return HalfKt.m253fixedToHalfyOCu0fQ(i, i8, i6 >>> i7, i6 & i7, 20);
        }
        t610 t610Var4 = u610.c;
        return m91constructorimpl((short) i);
    }

    /* JADX INFO: renamed from: toBits-impl, reason: not valid java name */
    public static final int m116toBitsimpl(short s) {
        return s & 65535;
    }

    /* JADX INFO: renamed from: toByte-impl, reason: not valid java name */
    public static final byte m117toByteimpl(short s) {
        return (byte) HalfKt.m255halfToShortxj2QHRw(s);
    }

    /* JADX INFO: renamed from: toDouble-impl, reason: not valid java name */
    public static final double m118toDoubleimpl(short s) {
        return HalfKt.m255halfToShortxj2QHRw(s);
    }

    /* JADX INFO: renamed from: toFloat-impl, reason: not valid java name */
    public static final float m119toFloatimpl(short s) {
        return HalfKt.m255halfToShortxj2QHRw(s);
    }

    /* JADX INFO: renamed from: toHexString-impl, reason: not valid java name */
    public static final String m120toHexStringimpl(short s) {
        StringBuilder sb = new StringBuilder();
        int i = 65535 & s;
        int i2 = i >>> 15;
        int i3 = (i >>> 10) & 31;
        int i4 = s & 1023;
        if (i3 != 31) {
            if (i2 == 1) {
                sb.append(CoreConstants.DASH_CHAR);
            }
            if (i3 != 0) {
                sb.append("0x1.");
                String string = Integer.toString(i4, CharsKt.checkRadix(16));
                string.getClass();
                String strReplaceFirst = new Regex("0{2,}$").b.matcher(string).replaceFirst("");
                strReplaceFirst.getClass();
                sb.append(strReplaceFirst);
                sb.append('p');
                sb.append(String.valueOf(i3 - 15));
            } else if (i4 == 0) {
                sb.append("0x0.0p0");
            } else {
                sb.append("0x0.");
                String string2 = Integer.toString(i4, CharsKt.checkRadix(16));
                string2.getClass();
                String strReplaceFirst2 = new Regex("0{2,}$").b.matcher(string2).replaceFirst("");
                strReplaceFirst2.getClass();
                sb.append(strReplaceFirst2);
                sb.append("p-14");
            }
        } else if (i4 == 0) {
            if (i2 != 0) {
                sb.append(CoreConstants.DASH_CHAR);
            }
            sb.append("Infinity");
        } else {
            sb.append("NaN");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: toInt-impl, reason: not valid java name */
    public static final int m121toIntimpl(short s) {
        return (int) HalfKt.m255halfToShortxj2QHRw(s);
    }

    /* JADX INFO: renamed from: toLong-impl, reason: not valid java name */
    public static final long m122toLongimpl(short s) {
        return (long) HalfKt.m255halfToShortxj2QHRw(s);
    }

    /* JADX INFO: renamed from: toShort-impl, reason: not valid java name */
    public static final short m123toShortimpl(short s) {
        return (short) HalfKt.m255halfToShortxj2QHRw(s);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m124toStringimpl(short s) {
        return String.valueOf(m119toFloatimpl(s));
    }

    /* JADX INFO: renamed from: unaryMinus-SjiOe_E, reason: not valid java name */
    public static final short m125unaryMinusSjiOe_E(short s) {
        t610 t610Var = u610.c;
        return m91constructorimpl((short) ((s & 65535) ^ 32768));
    }

    /* JADX INFO: renamed from: unaryPlus-SjiOe_E, reason: not valid java name */
    public static final short m126unaryPlusSjiOe_E(short s) {
        return m91constructorimpl(s);
    }

    /* JADX INFO: renamed from: withSign-5SPjhV8, reason: not valid java name */
    public static final short m127withSign5SPjhV8(short s, short s2) {
        short s3 = (short) ((s & Short.MAX_VALUE) | (s2 & Short.MIN_VALUE));
        t610 t610Var = u610.c;
        return m91constructorimpl(s3);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Half half) {
        return m128compareToFqSqZzs(half.getV());
    }

    public boolean equals(Object obj) {
        return m94equalsimpl(this.v, obj);
    }

    public int hashCode() {
        return m101hashCodeimpl(this.v);
    }

    public String toString() {
        return m124toStringimpl(this.v);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name and from getter */
    public final /* synthetic */ short getV() {
        return this.v;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0005¢\u0006\u0004\b!\u0010\"R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0013\u0010\r\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000e\u0010\tR\u0013\u0010\u000f\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u0010\u0010\tR\u0013\u0010\u0011\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u0012\u0010\tR\u0013\u0010\u0013\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u0014\u0010\tR\u0013\u0010\u0015\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u0016\u0010\tR\u0013\u0010\u0017\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u0018\u0010\tR\u0013\u0010\u0019\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u001a\u0010\tR\u0013\u0010\u001b\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u001c\u0010\tR\u0013\u0010\u001d\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u001e\u0010\t¨\u0006#"}, d2 = {"Lcom/google/android/filament/utils/Half$Companion;", "", "<init>", "()V", "SIZE", "", "EPSILON", "Lcom/google/android/filament/utils/Half;", "getEPSILON-SjiOe_E", "()S", "S", "MAX_EXPONENT", "MIN_EXPONENT", "LOWEST_VALUE", "getLOWEST_VALUE-SjiOe_E", "MAX_VALUE", "getMAX_VALUE-SjiOe_E", "MIN_NORMAL", "getMIN_NORMAL-SjiOe_E", "MIN_VALUE", "getMIN_VALUE-SjiOe_E", "NaN", "getNaN-SjiOe_E", "NEGATIVE_INFINITY", "getNEGATIVE_INFINITY-SjiOe_E", "NEGATIVE_ZERO", "getNEGATIVE_ZERO-SjiOe_E", "POSITIVE_INFINITY", "getPOSITIVE_INFINITY-SjiOe_E", "POSITIVE_ZERO", "getPOSITIVE_ZERO-SjiOe_E", "fromBits", "bits", "fromBits-YoEgL-c", "(I)S", "filament-utils-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: fromBits-YoEgL-c, reason: not valid java name */
        public final short m130fromBitsYoEgLc(int bits) {
            short s = (short) (65535 & bits);
            t610 t610Var = u610.c;
            return Half.m91constructorimpl(s);
        }

        /* JADX INFO: renamed from: getEPSILON-SjiOe_E, reason: not valid java name */
        public final short m131getEPSILONSjiOe_E() {
            return Half.EPSILON;
        }

        /* JADX INFO: renamed from: getLOWEST_VALUE-SjiOe_E, reason: not valid java name */
        public final short m132getLOWEST_VALUESjiOe_E() {
            return Half.LOWEST_VALUE;
        }

        /* JADX INFO: renamed from: getMAX_VALUE-SjiOe_E, reason: not valid java name */
        public final short m133getMAX_VALUESjiOe_E() {
            return Half.MAX_VALUE;
        }

        /* JADX INFO: renamed from: getMIN_NORMAL-SjiOe_E, reason: not valid java name */
        public final short m134getMIN_NORMALSjiOe_E() {
            return Half.MIN_NORMAL;
        }

        /* JADX INFO: renamed from: getMIN_VALUE-SjiOe_E, reason: not valid java name */
        public final short m135getMIN_VALUESjiOe_E() {
            return Half.MIN_VALUE;
        }

        /* JADX INFO: renamed from: getNEGATIVE_INFINITY-SjiOe_E, reason: not valid java name */
        public final short m136getNEGATIVE_INFINITYSjiOe_E() {
            return Half.NEGATIVE_INFINITY;
        }

        /* JADX INFO: renamed from: getNEGATIVE_ZERO-SjiOe_E, reason: not valid java name */
        public final short m137getNEGATIVE_ZEROSjiOe_E() {
            return Half.NEGATIVE_ZERO;
        }

        /* JADX INFO: renamed from: getNaN-SjiOe_E, reason: not valid java name */
        public final short m138getNaNSjiOe_E() {
            return Half.NaN;
        }

        /* JADX INFO: renamed from: getPOSITIVE_INFINITY-SjiOe_E, reason: not valid java name */
        public final short m139getPOSITIVE_INFINITYSjiOe_E() {
            return Half.POSITIVE_INFINITY;
        }

        /* JADX INFO: renamed from: getPOSITIVE_ZERO-SjiOe_E, reason: not valid java name */
        public final short m140getPOSITIVE_ZEROSjiOe_E() {
            return Half.POSITIVE_ZERO;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static short m91constructorimpl(short s) {
        return s;
    }

    /* JADX INFO: renamed from: compareTo-FqSqZzs, reason: not valid java name */
    public int m128compareToFqSqZzs(short s) {
        return m90compareToFqSqZzs(this.v, s);
    }
}
