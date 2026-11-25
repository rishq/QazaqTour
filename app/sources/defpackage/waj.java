package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.view.View;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.chrono.ChronoZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.time.temporal.TemporalAccessor;
import java.time.temporal.WeekFields;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.MissingFieldException;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class waj {
    public static Class a;
    public static Method b;
    public static Method c;
    public static Method d;

    public static final void A(yhz yhzVar, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(408035418);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(yhzVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            String strB = yhzVar.g;
            if (strB == null) {
                wceVar.F0(1280018247);
                strB = yhzVar.b(wceVar);
            } else {
                wceVar.F0(1280017317);
            }
            wceVar.w(false);
            o7lVar2 = o7lVar;
            B(strB, new bpy(R.string.default_trail_image_content_description), yhzVar.o, o7lVar2, 0.0f, wceVar, (i2 << 6) & 7168, 16);
        } else {
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lux(yhzVar, o7lVar2, i, (byte) 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:45:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:57:0x013b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0145  */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    public static final void B(String str, cpy cpyVar, boolean z, o7l o7lVar, float f, rk5 rk5Var, int i, int i2) {
        int i3;
        float f2;
        boolean z2;
        float f3;
        f6s f6sVarE;
        vuh vuhVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1291361296);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.h(cpyVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.i(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        int i4 = i2 & 16;
        if (i4 == 0) {
            if ((i & 24576) == 0) {
                f2 = f;
                i3 |= wceVar.e(f2) ? 16384 : 8192;
            }
            if ((i3 & 9363) != 9362) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i3 & 1, z2)) {
                if (i4 != 0) {
                    f3 = 1.0f;
                } else {
                    f3 = f2;
                }
                Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
                zfx.b.getClass();
                o7l o7lVarN = jq6.n(1.0f, yg8.n(hzg.i(o7lVar, pwt.b(y29.l)), ry8.d.d(wceVar), bb20.k), true);
                ka3 ka3Var = jy9.c;
                mok mokVarC = rj3.c(ka3Var, false);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarN);
                jk5.j0.getClass();
                vuhVar = ik5.b;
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
                l7l l7lVar = l7l.b;
                o7l o7lVarD = phw.d(l7lVar, 1.0f);
                pcg pcgVar = new pcg(context);
                pcgVar.c = str;
                p45.c(pcgVar.a(), cpyVar.c(wceVar, (i3 >> 3) & 14), o7lVarD, null, ofj.g, wceVar, 1573248, 4024);
                y(z, ut3.F0(fk3.a.a(l7lVar, ka3Var), y29.C), f3, wceVar, (i3 >> 6) & 910);
                wceVar.w(true);
            } else {
                wceVar.w0();
                f3 = f2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new vhz(str, cpyVar, z, o7lVar, f3, i, i2);
            }
        }
        i3 |= 24576;
        f2 = f;
        if ((i3 & 9363) != 9362) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar.t0(i3 & 1, z2)) {
            if (i4 != 0) {
                f3 = 1.0f;
            } else {
                f3 = f2;
            }
            Context context2 = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            zfx.b.getClass();
            o7l o7lVarN2 = jq6.n(1.0f, yg8.n(hzg.i(o7lVar, pwt.b(y29.l)), ry8.d.d(wceVar), bb20.k), true);
            ka3 ka3Var2 = jy9.c;
            mok mokVarC2 = rj3.c(ka3Var2, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarN2);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC2, ik5.g);
            h7z.f(wceVar, q2qVarP2, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF2, ik5.d);
            l7l l7lVar2 = l7l.b;
            o7l o7lVarD2 = phw.d(l7lVar2, 1.0f);
            pcg pcgVar2 = new pcg(context2);
            pcgVar2.c = str;
            p45.c(pcgVar2.a(), cpyVar.c(wceVar, (i3 >> 3) & 14), o7lVarD2, null, ofj.g, wceVar, 1573248, 4024);
            y(z, ut3.F0(fk3.a.a(l7lVar2, ka3Var2), y29.C), f3, wceVar, (i3 >> 6) & 910);
            wceVar.w(true);
        } else {
            wceVar.w0();
            f3 = f2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vhz(str, cpyVar, z, o7lVar, f3, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:25:0x0045  */
    /* JADX WARN: Code duplicated, block: B:27:0x0049  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0076  */
    /* JADX WARN: Code duplicated, block: B:47:0x007b  */
    /* JADX WARN: Code duplicated, block: B:49:0x007f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x0096  */
    /* JADX WARN: Code duplicated, block: B:60:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00af  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00be  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00de  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:83:0x011a  */
    /* JADX WARN: Code duplicated, block: B:86:0x0127  */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    public static final void C(yhz yhzVar, o7l o7lVar, Function0 function0, Function0 function1, Function0 function2, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        int i4;
        Function0 function3;
        int i5;
        int i6;
        Function0 function4;
        int i7;
        int i8;
        Function0 function5;
        int i9;
        boolean z;
        o7l o7lVar3;
        Function0 function6;
        Function0 function7;
        Function0 function8;
        f6s f6sVarE;
        pk5 pk5Var;
        Function0 function9;
        Object objO0;
        Object objO1;
        Object objO2;
        yhzVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-809564432);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(yhzVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & 48) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar.h(o7lVar2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    function3 = function0;
                    if (wceVar.j(function3)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        function4 = function1;
                        if (wceVar.j(function4)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 16;
                    if (i8 != 0) {
                        if ((i & 24576) == 0) {
                            function5 = function2;
                            if (wceVar.j(function5)) {
                                i9 = 16384;
                            } else {
                                i9 = 8192;
                            }
                            i3 |= i9;
                        }
                        if ((i3 & 9363) != 9362) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar.t0(i3 & 1, z)) {
                            if (i10 != 0) {
                                o7lVar3 = l7l.b;
                            } else {
                                o7lVar3 = o7lVar2;
                            }
                            pk5Var = qk5.a;
                            if (i4 != 0) {
                                objO2 = wceVar.o0();
                                if (objO2 == pk5Var) {
                                    objO2 = new e3z((byte) 7);
                                    wceVar.R0(objO2);
                                }
                                function9 = (Function0) objO2;
                            } else {
                                function9 = function3;
                            }
                            if (i6 != 0) {
                                objO1 = wceVar.o0();
                                if (objO1 == pk5Var) {
                                    objO1 = new e3z((byte) 8);
                                    wceVar.R0(objO1);
                                }
                                function7 = (Function0) objO1;
                            } else {
                                function7 = function4;
                            }
                            if (i8 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new e3z((byte) 9);
                                    wceVar.R0(objO0);
                                }
                                function8 = (Function0) objO0;
                                function6 = function9;
                            } else {
                                function6 = function9;
                                function8 = function5;
                            }
                            int i11 = (i3 & 14) | 48;
                            int i12 = i3 << 6;
                            c(yhzVar, (pm9) ut3.d0(yhzVar.j, wceVar, 0).getValue(), o7lVar3, function6, function7, function8, wceVar, (i12 & 3670016) | i11 | (i12 & 7168) | (57344 & i12) | (458752 & i12));
                        } else {
                            wceVar.w0();
                            o7lVar3 = o7lVar2;
                            function6 = function3;
                            function7 = function4;
                            function8 = function5;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new bi(yhzVar, o7lVar3, function6, function7, function8, i, i2, (byte) 15, false);
                        }
                    }
                    i3 |= 24576;
                    function5 = function2;
                    if ((i3 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i3 & 1, z)) {
                        if (i10 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar2;
                        }
                        pk5Var = qk5.a;
                        if (i4 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == pk5Var) {
                                objO2 = new e3z((byte) 7);
                                wceVar.R0(objO2);
                            }
                            function9 = (Function0) objO2;
                        } else {
                            function9 = function3;
                        }
                        if (i6 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new e3z((byte) 8);
                                wceVar.R0(objO1);
                            }
                            function7 = (Function0) objO1;
                        } else {
                            function7 = function4;
                        }
                        if (i8 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new e3z((byte) 9);
                                wceVar.R0(objO0);
                            }
                            function8 = (Function0) objO0;
                            function6 = function9;
                        } else {
                            function6 = function9;
                            function8 = function5;
                        }
                        int i13 = (i3 & 14) | 48;
                        int i14 = i3 << 6;
                        c(yhzVar, (pm9) ut3.d0(yhzVar.j, wceVar, 0).getValue(), o7lVar3, function6, function7, function8, wceVar, (i14 & 3670016) | i13 | (i14 & 7168) | (57344 & i14) | (458752 & i14));
                    } else {
                        wceVar.w0();
                        o7lVar3 = o7lVar2;
                        function6 = function3;
                        function7 = function4;
                        function8 = function5;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new bi(yhzVar, o7lVar3, function6, function7, function8, i, i2, (byte) 15, false);
                    }
                }
                i3 |= 3072;
                function4 = function1;
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        function5 = function2;
                        if (wceVar.j(function5)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i3 & 1, z)) {
                        if (i10 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar2;
                        }
                        pk5Var = qk5.a;
                        if (i4 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == pk5Var) {
                                objO2 = new e3z((byte) 7);
                                wceVar.R0(objO2);
                            }
                            function9 = (Function0) objO2;
                        } else {
                            function9 = function3;
                        }
                        if (i6 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new e3z((byte) 8);
                                wceVar.R0(objO1);
                            }
                            function7 = (Function0) objO1;
                        } else {
                            function7 = function4;
                        }
                        if (i8 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new e3z((byte) 9);
                                wceVar.R0(objO0);
                            }
                            function8 = (Function0) objO0;
                            function6 = function9;
                        } else {
                            function6 = function9;
                            function8 = function5;
                        }
                        int i15 = (i3 & 14) | 48;
                        int i16 = i3 << 6;
                        c(yhzVar, (pm9) ut3.d0(yhzVar.j, wceVar, 0).getValue(), o7lVar3, function6, function7, function8, wceVar, (i16 & 3670016) | i15 | (i16 & 7168) | (57344 & i16) | (458752 & i16));
                    } else {
                        wceVar.w0();
                        o7lVar3 = o7lVar2;
                        function6 = function3;
                        function7 = function4;
                        function8 = function5;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new bi(yhzVar, o7lVar3, function6, function7, function8, i, i2, (byte) 15, false);
                    }
                }
                i3 |= 24576;
                function5 = function2;
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i3 & 1, z)) {
                    if (i10 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    pk5Var = qk5.a;
                    if (i4 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new e3z((byte) 7);
                            wceVar.R0(objO2);
                        }
                        function9 = (Function0) objO2;
                    } else {
                        function9 = function3;
                    }
                    if (i6 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new e3z((byte) 8);
                            wceVar.R0(objO1);
                        }
                        function7 = (Function0) objO1;
                    } else {
                        function7 = function4;
                    }
                    if (i8 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new e3z((byte) 9);
                            wceVar.R0(objO0);
                        }
                        function8 = (Function0) objO0;
                        function6 = function9;
                    } else {
                        function6 = function9;
                        function8 = function5;
                    }
                    int i17 = (i3 & 14) | 48;
                    int i18 = i3 << 6;
                    c(yhzVar, (pm9) ut3.d0(yhzVar.j, wceVar, 0).getValue(), o7lVar3, function6, function7, function8, wceVar, (i18 & 3670016) | i17 | (i18 & 7168) | (57344 & i18) | (458752 & i18));
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    function6 = function3;
                    function7 = function4;
                    function8 = function5;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new bi(yhzVar, o7lVar3, function6, function7, function8, i, i2, (byte) 15, false);
                }
            }
            i3 |= 384;
            function3 = function0;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    function4 = function1;
                    if (wceVar.j(function4)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        function5 = function2;
                        if (wceVar.j(function5)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i3 & 1, z)) {
                        if (i10 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar2;
                        }
                        pk5Var = qk5.a;
                        if (i4 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == pk5Var) {
                                objO2 = new e3z((byte) 7);
                                wceVar.R0(objO2);
                            }
                            function9 = (Function0) objO2;
                        } else {
                            function9 = function3;
                        }
                        if (i6 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new e3z((byte) 8);
                                wceVar.R0(objO1);
                            }
                            function7 = (Function0) objO1;
                        } else {
                            function7 = function4;
                        }
                        if (i8 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new e3z((byte) 9);
                                wceVar.R0(objO0);
                            }
                            function8 = (Function0) objO0;
                            function6 = function9;
                        } else {
                            function6 = function9;
                            function8 = function5;
                        }
                        int i19 = (i3 & 14) | 48;
                        int i110 = i3 << 6;
                        c(yhzVar, (pm9) ut3.d0(yhzVar.j, wceVar, 0).getValue(), o7lVar3, function6, function7, function8, wceVar, (i110 & 3670016) | i19 | (i110 & 7168) | (57344 & i110) | (458752 & i110));
                    } else {
                        wceVar.w0();
                        o7lVar3 = o7lVar2;
                        function6 = function3;
                        function7 = function4;
                        function8 = function5;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new bi(yhzVar, o7lVar3, function6, function7, function8, i, i2, (byte) 15, false);
                    }
                }
                i3 |= 24576;
                function5 = function2;
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i3 & 1, z)) {
                    if (i10 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    pk5Var = qk5.a;
                    if (i4 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new e3z((byte) 7);
                            wceVar.R0(objO2);
                        }
                        function9 = (Function0) objO2;
                    } else {
                        function9 = function3;
                    }
                    if (i6 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new e3z((byte) 8);
                            wceVar.R0(objO1);
                        }
                        function7 = (Function0) objO1;
                    } else {
                        function7 = function4;
                    }
                    if (i8 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new e3z((byte) 9);
                            wceVar.R0(objO0);
                        }
                        function8 = (Function0) objO0;
                        function6 = function9;
                    } else {
                        function6 = function9;
                        function8 = function5;
                    }
                    int i111 = (i3 & 14) | 48;
                    int i112 = i3 << 6;
                    c(yhzVar, (pm9) ut3.d0(yhzVar.j, wceVar, 0).getValue(), o7lVar3, function6, function7, function8, wceVar, (i112 & 3670016) | i111 | (i112 & 7168) | (57344 & i112) | (458752 & i112));
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    function6 = function3;
                    function7 = function4;
                    function8 = function5;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new bi(yhzVar, o7lVar3, function6, function7, function8, i, i2, (byte) 15, false);
                }
            }
            i3 |= 3072;
            function4 = function1;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    function5 = function2;
                    if (wceVar.j(function5)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i3 & 1, z)) {
                    if (i10 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    pk5Var = qk5.a;
                    if (i4 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new e3z((byte) 7);
                            wceVar.R0(objO2);
                        }
                        function9 = (Function0) objO2;
                    } else {
                        function9 = function3;
                    }
                    if (i6 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new e3z((byte) 8);
                            wceVar.R0(objO1);
                        }
                        function7 = (Function0) objO1;
                    } else {
                        function7 = function4;
                    }
                    if (i8 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new e3z((byte) 9);
                            wceVar.R0(objO0);
                        }
                        function8 = (Function0) objO0;
                        function6 = function9;
                    } else {
                        function6 = function9;
                        function8 = function5;
                    }
                    int i113 = (i3 & 14) | 48;
                    int i114 = i3 << 6;
                    c(yhzVar, (pm9) ut3.d0(yhzVar.j, wceVar, 0).getValue(), o7lVar3, function6, function7, function8, wceVar, (i114 & 3670016) | i113 | (i114 & 7168) | (57344 & i114) | (458752 & i114));
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    function6 = function3;
                    function7 = function4;
                    function8 = function5;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new bi(yhzVar, o7lVar3, function6, function7, function8, i, i2, (byte) 15, false);
                }
            }
            i3 |= 24576;
            function5 = function2;
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                if (i10 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                pk5Var = qk5.a;
                if (i4 != 0) {
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new e3z((byte) 7);
                        wceVar.R0(objO2);
                    }
                    function9 = (Function0) objO2;
                } else {
                    function9 = function3;
                }
                if (i6 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new e3z((byte) 8);
                        wceVar.R0(objO1);
                    }
                    function7 = (Function0) objO1;
                } else {
                    function7 = function4;
                }
                if (i8 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new e3z((byte) 9);
                        wceVar.R0(objO0);
                    }
                    function8 = (Function0) objO0;
                    function6 = function9;
                } else {
                    function6 = function9;
                    function8 = function5;
                }
                int i115 = (i3 & 14) | 48;
                int i116 = i3 << 6;
                c(yhzVar, (pm9) ut3.d0(yhzVar.j, wceVar, 0).getValue(), o7lVar3, function6, function7, function8, wceVar, (i116 & 3670016) | i115 | (i116 & 7168) | (57344 & i116) | (458752 & i116));
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                function6 = function3;
                function7 = function4;
                function8 = function5;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bi(yhzVar, o7lVar3, function6, function7, function8, i, i2, (byte) 15, false);
            }
        }
        i3 |= 48;
        o7lVar2 = o7lVar;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                function3 = function0;
                if (wceVar.j(function3)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    function4 = function1;
                    if (wceVar.j(function4)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        function5 = function2;
                        if (wceVar.j(function5)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i3 & 1, z)) {
                        if (i10 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar2;
                        }
                        pk5Var = qk5.a;
                        if (i4 != 0) {
                            objO2 = wceVar.o0();
                            if (objO2 == pk5Var) {
                                objO2 = new e3z((byte) 7);
                                wceVar.R0(objO2);
                            }
                            function9 = (Function0) objO2;
                        } else {
                            function9 = function3;
                        }
                        if (i6 != 0) {
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new e3z((byte) 8);
                                wceVar.R0(objO1);
                            }
                            function7 = (Function0) objO1;
                        } else {
                            function7 = function4;
                        }
                        if (i8 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new e3z((byte) 9);
                                wceVar.R0(objO0);
                            }
                            function8 = (Function0) objO0;
                            function6 = function9;
                        } else {
                            function6 = function9;
                            function8 = function5;
                        }
                        int i117 = (i3 & 14) | 48;
                        int i118 = i3 << 6;
                        c(yhzVar, (pm9) ut3.d0(yhzVar.j, wceVar, 0).getValue(), o7lVar3, function6, function7, function8, wceVar, (i118 & 3670016) | i117 | (i118 & 7168) | (57344 & i118) | (458752 & i118));
                    } else {
                        wceVar.w0();
                        o7lVar3 = o7lVar2;
                        function6 = function3;
                        function7 = function4;
                        function8 = function5;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new bi(yhzVar, o7lVar3, function6, function7, function8, i, i2, (byte) 15, false);
                    }
                }
                i3 |= 24576;
                function5 = function2;
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i3 & 1, z)) {
                    if (i10 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    pk5Var = qk5.a;
                    if (i4 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new e3z((byte) 7);
                            wceVar.R0(objO2);
                        }
                        function9 = (Function0) objO2;
                    } else {
                        function9 = function3;
                    }
                    if (i6 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new e3z((byte) 8);
                            wceVar.R0(objO1);
                        }
                        function7 = (Function0) objO1;
                    } else {
                        function7 = function4;
                    }
                    if (i8 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new e3z((byte) 9);
                            wceVar.R0(objO0);
                        }
                        function8 = (Function0) objO0;
                        function6 = function9;
                    } else {
                        function6 = function9;
                        function8 = function5;
                    }
                    int i119 = (i3 & 14) | 48;
                    int i1110 = i3 << 6;
                    c(yhzVar, (pm9) ut3.d0(yhzVar.j, wceVar, 0).getValue(), o7lVar3, function6, function7, function8, wceVar, (i1110 & 3670016) | i119 | (i1110 & 7168) | (57344 & i1110) | (458752 & i1110));
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    function6 = function3;
                    function7 = function4;
                    function8 = function5;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new bi(yhzVar, o7lVar3, function6, function7, function8, i, i2, (byte) 15, false);
                }
            }
            i3 |= 3072;
            function4 = function1;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    function5 = function2;
                    if (wceVar.j(function5)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i3 & 1, z)) {
                    if (i10 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    pk5Var = qk5.a;
                    if (i4 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new e3z((byte) 7);
                            wceVar.R0(objO2);
                        }
                        function9 = (Function0) objO2;
                    } else {
                        function9 = function3;
                    }
                    if (i6 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new e3z((byte) 8);
                            wceVar.R0(objO1);
                        }
                        function7 = (Function0) objO1;
                    } else {
                        function7 = function4;
                    }
                    if (i8 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new e3z((byte) 9);
                            wceVar.R0(objO0);
                        }
                        function8 = (Function0) objO0;
                        function6 = function9;
                    } else {
                        function6 = function9;
                        function8 = function5;
                    }
                    int i1111 = (i3 & 14) | 48;
                    int i1112 = i3 << 6;
                    c(yhzVar, (pm9) ut3.d0(yhzVar.j, wceVar, 0).getValue(), o7lVar3, function6, function7, function8, wceVar, (i1112 & 3670016) | i1111 | (i1112 & 7168) | (57344 & i1112) | (458752 & i1112));
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    function6 = function3;
                    function7 = function4;
                    function8 = function5;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new bi(yhzVar, o7lVar3, function6, function7, function8, i, i2, (byte) 15, false);
                }
            }
            i3 |= 24576;
            function5 = function2;
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                if (i10 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                pk5Var = qk5.a;
                if (i4 != 0) {
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new e3z((byte) 7);
                        wceVar.R0(objO2);
                    }
                    function9 = (Function0) objO2;
                } else {
                    function9 = function3;
                }
                if (i6 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new e3z((byte) 8);
                        wceVar.R0(objO1);
                    }
                    function7 = (Function0) objO1;
                } else {
                    function7 = function4;
                }
                if (i8 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new e3z((byte) 9);
                        wceVar.R0(objO0);
                    }
                    function8 = (Function0) objO0;
                    function6 = function9;
                } else {
                    function6 = function9;
                    function8 = function5;
                }
                int i1113 = (i3 & 14) | 48;
                int i1114 = i3 << 6;
                c(yhzVar, (pm9) ut3.d0(yhzVar.j, wceVar, 0).getValue(), o7lVar3, function6, function7, function8, wceVar, (i1114 & 3670016) | i1113 | (i1114 & 7168) | (57344 & i1114) | (458752 & i1114));
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                function6 = function3;
                function7 = function4;
                function8 = function5;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bi(yhzVar, o7lVar3, function6, function7, function8, i, i2, (byte) 15, false);
            }
        }
        i3 |= 384;
        function3 = function0;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                function4 = function1;
                if (wceVar.j(function4)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    function5 = function2;
                    if (wceVar.j(function5)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i3 & 1, z)) {
                    if (i10 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    pk5Var = qk5.a;
                    if (i4 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new e3z((byte) 7);
                            wceVar.R0(objO2);
                        }
                        function9 = (Function0) objO2;
                    } else {
                        function9 = function3;
                    }
                    if (i6 != 0) {
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new e3z((byte) 8);
                            wceVar.R0(objO1);
                        }
                        function7 = (Function0) objO1;
                    } else {
                        function7 = function4;
                    }
                    if (i8 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new e3z((byte) 9);
                            wceVar.R0(objO0);
                        }
                        function8 = (Function0) objO0;
                        function6 = function9;
                    } else {
                        function6 = function9;
                        function8 = function5;
                    }
                    int i1115 = (i3 & 14) | 48;
                    int i1116 = i3 << 6;
                    c(yhzVar, (pm9) ut3.d0(yhzVar.j, wceVar, 0).getValue(), o7lVar3, function6, function7, function8, wceVar, (i1116 & 3670016) | i1115 | (i1116 & 7168) | (57344 & i1116) | (458752 & i1116));
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    function6 = function3;
                    function7 = function4;
                    function8 = function5;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new bi(yhzVar, o7lVar3, function6, function7, function8, i, i2, (byte) 15, false);
                }
            }
            i3 |= 24576;
            function5 = function2;
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                if (i10 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                pk5Var = qk5.a;
                if (i4 != 0) {
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new e3z((byte) 7);
                        wceVar.R0(objO2);
                    }
                    function9 = (Function0) objO2;
                } else {
                    function9 = function3;
                }
                if (i6 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new e3z((byte) 8);
                        wceVar.R0(objO1);
                    }
                    function7 = (Function0) objO1;
                } else {
                    function7 = function4;
                }
                if (i8 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new e3z((byte) 9);
                        wceVar.R0(objO0);
                    }
                    function8 = (Function0) objO0;
                    function6 = function9;
                } else {
                    function6 = function9;
                    function8 = function5;
                }
                int i1117 = (i3 & 14) | 48;
                int i1118 = i3 << 6;
                c(yhzVar, (pm9) ut3.d0(yhzVar.j, wceVar, 0).getValue(), o7lVar3, function6, function7, function8, wceVar, (i1118 & 3670016) | i1117 | (i1118 & 7168) | (57344 & i1118) | (458752 & i1118));
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                function6 = function3;
                function7 = function4;
                function8 = function5;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bi(yhzVar, o7lVar3, function6, function7, function8, i, i2, (byte) 15, false);
            }
        }
        i3 |= 3072;
        function4 = function1;
        i8 = i2 & 16;
        if (i8 != 0) {
            if ((i & 24576) == 0) {
                function5 = function2;
                if (wceVar.j(function5)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                if (i10 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                pk5Var = qk5.a;
                if (i4 != 0) {
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new e3z((byte) 7);
                        wceVar.R0(objO2);
                    }
                    function9 = (Function0) objO2;
                } else {
                    function9 = function3;
                }
                if (i6 != 0) {
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new e3z((byte) 8);
                        wceVar.R0(objO1);
                    }
                    function7 = (Function0) objO1;
                } else {
                    function7 = function4;
                }
                if (i8 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new e3z((byte) 9);
                        wceVar.R0(objO0);
                    }
                    function8 = (Function0) objO0;
                    function6 = function9;
                } else {
                    function6 = function9;
                    function8 = function5;
                }
                int i1119 = (i3 & 14) | 48;
                int i11110 = i3 << 6;
                c(yhzVar, (pm9) ut3.d0(yhzVar.j, wceVar, 0).getValue(), o7lVar3, function6, function7, function8, wceVar, (i11110 & 3670016) | i1119 | (i11110 & 7168) | (57344 & i11110) | (458752 & i11110));
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                function6 = function3;
                function7 = function4;
                function8 = function5;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bi(yhzVar, o7lVar3, function6, function7, function8, i, i2, (byte) 15, false);
            }
        }
        i3 |= 24576;
        function5 = function2;
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i3 & 1, z)) {
            if (i10 != 0) {
                o7lVar3 = l7l.b;
            } else {
                o7lVar3 = o7lVar2;
            }
            pk5Var = qk5.a;
            if (i4 != 0) {
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new e3z((byte) 7);
                    wceVar.R0(objO2);
                }
                function9 = (Function0) objO2;
            } else {
                function9 = function3;
            }
            if (i6 != 0) {
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = new e3z((byte) 8);
                    wceVar.R0(objO1);
                }
                function7 = (Function0) objO1;
            } else {
                function7 = function4;
            }
            if (i8 != 0) {
                objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = new e3z((byte) 9);
                    wceVar.R0(objO0);
                }
                function8 = (Function0) objO0;
                function6 = function9;
            } else {
                function6 = function9;
                function8 = function5;
            }
            int i11111 = (i3 & 14) | 48;
            int i11112 = i3 << 6;
            c(yhzVar, (pm9) ut3.d0(yhzVar.j, wceVar, 0).getValue(), o7lVar3, function6, function7, function8, wceVar, (i11112 & 3670016) | i11111 | (i11112 & 7168) | (57344 & i11112) | (458752 & i11112));
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
            function6 = function3;
            function7 = function4;
            function8 = function5;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bi(yhzVar, o7lVar3, function6, function7, function8, i, i2, (byte) 15, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011b  */
    /* JADX WARN: Code duplicated, block: B:101:0x011f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0125  */
    /* JADX WARN: Code duplicated, block: B:106:0x012b  */
    /* JADX WARN: Code duplicated, block: B:108:0x013a  */
    /* JADX WARN: Code duplicated, block: B:110:0x013e  */
    /* JADX WARN: Code duplicated, block: B:112:0x0144  */
    /* JADX WARN: Code duplicated, block: B:114:0x0154  */
    /* JADX WARN: Code duplicated, block: B:117:0x0160  */
    /* JADX WARN: Code duplicated, block: B:119:0x016f  */
    /* JADX WARN: Code duplicated, block: B:121:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:124:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:25:0x0045  */
    /* JADX WARN: Code duplicated, block: B:27:0x0049  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0076  */
    /* JADX WARN: Code duplicated, block: B:47:0x007b  */
    /* JADX WARN: Code duplicated, block: B:49:0x007f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x0097  */
    /* JADX WARN: Code duplicated, block: B:60:0x009a  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:82:0x00de  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:91:0x0105  */
    /* JADX WARN: Code duplicated, block: B:94:0x010d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0110  */
    /* JADX WARN: Code duplicated, block: B:97:0x0114  */
    /* JADX WARN: Code duplicated, block: B:98:0x0117  */
    public static final void D(final yhz yhzVar, o7l o7lVar, float f, float f2, Function2 function2, Function0 function0, Function0 function1, final Function0 function3, rk5 rk5Var, final int i, final int i2) {
        int i3;
        o7l o7lVar2;
        int i4;
        float f3;
        int i5;
        int i6;
        float f4;
        int i7;
        int i8;
        Function2 function4;
        int i9;
        int i10;
        Function0 function5;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z;
        wce wceVar;
        final o7l o7lVar3;
        final float f5;
        final float f6;
        final Function2 function6;
        final Function0 function7;
        final Function0 function8;
        f6s f6sVarE;
        int i15;
        o7l o7lVar4;
        float f7;
        float f8;
        Function2 function9;
        pk5 pk5Var;
        Function0 function10;
        Function0 function11;
        String strB;
        Object objO0;
        Object objO1;
        int i16;
        yhzVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1683974152);
        if ((i & 6) == 0) {
            i3 = (wceVar2.h(yhzVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i17 = i2 & 2;
        if (i17 == 0) {
            if ((i & 48) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar2.h(o7lVar2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    f3 = f;
                    if (wceVar2.e(f3)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        f4 = f2;
                        if (wceVar2.e(f4)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 16;
                    if (i8 != 0) {
                        if ((i & 24576) == 0) {
                            function4 = function2;
                            if (wceVar2.j(function4)) {
                                i9 = 16384;
                            } else {
                                i9 = 8192;
                            }
                            i3 |= i9;
                        }
                        i10 = i2 & 32;
                        if (i10 != 0) {
                            if ((196608 & i) == 0) {
                                function5 = function0;
                                if (wceVar2.j(function5)) {
                                    i11 = 131072;
                                } else {
                                    i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                                }
                                i3 |= i11;
                            }
                            i12 = i2 & 64;
                            if (i12 != 0) {
                                i3 |= 1572864;
                            } else if ((i & 1572864) == 0) {
                                if (wceVar2.j(function1)) {
                                    i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                                } else {
                                    i13 = 524288;
                                }
                                i3 |= i13;
                            }
                            if ((i & 12582912) == 0) {
                                int i18 = i3;
                                if (wceVar2.j(function3)) {
                                    i16 = 8388608;
                                } else {
                                    i16 = 4194304;
                                }
                                i14 = i18 | i16;
                            } else {
                                i14 = i3;
                            }
                            if ((i14 & 4793491) != 4793490) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (wceVar2.t0(i14 & 1, z)) {
                                if (i17 != 0) {
                                    int i19 = i14;
                                    o7lVar4 = l7l.b;
                                    i15 = i19;
                                } else {
                                    i15 = i14;
                                    o7lVar4 = o7lVar2;
                                }
                                if (i4 != 0) {
                                    f7 = 1.0f;
                                } else {
                                    f7 = f3;
                                }
                                if (i6 != 0) {
                                    f8 = 1.0f;
                                } else {
                                    f8 = f4;
                                }
                                if (i8 != 0) {
                                    function9 = null;
                                } else {
                                    function9 = function4;
                                }
                                pk5Var = qk5.a;
                                if (i10 != 0) {
                                    objO1 = wceVar2.o0();
                                    if (objO1 == pk5Var) {
                                        objO1 = new e3z((byte) 12);
                                        wceVar2.R0(objO1);
                                    }
                                    function10 = (Function0) objO1;
                                } else {
                                    function10 = function5;
                                }
                                if (i12 != 0) {
                                    objO0 = wceVar2.o0();
                                    if (objO0 == pk5Var) {
                                        objO0 = new e3z(HttpConstants.CR);
                                        wceVar2.R0(objO0);
                                    }
                                    function11 = (Function0) objO0;
                                } else {
                                    function11 = function1;
                                }
                                uhl uhlVarD0 = ut3.d0(yhzVar.j, wceVar2, 0);
                                strB = yhzVar.g;
                                if (strB == null) {
                                    wceVar2.F0(-903493707);
                                    strB = yhzVar.b(wceVar2);
                                } else {
                                    wceVar2.F0(-903494637);
                                }
                                wceVar2.w(false);
                                String str = strB;
                                int i20 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
                                int i21 = ((i15 >> 9) & 14) | 1572864;
                                int i22 = i15 >> 6;
                                wceVar = wceVar2;
                                d(str, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD0.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i20, i21 | (i22 & 896) | (i22 & 7168) | (57344 & i22) | (i22 & 458752), 2048);
                                o7lVar3 = o7lVar4;
                                f5 = f7;
                                f6 = f8;
                                function6 = function9;
                                function7 = function10;
                                function8 = function11;
                            } else {
                                wceVar = wceVar2;
                                wceVar.w0();
                                o7lVar3 = o7lVar2;
                                f5 = f3;
                                f6 = f4;
                                function6 = function4;
                                function7 = function5;
                                function8 = function1;
                            }
                            f6sVarE = wceVar.E();
                            if (f6sVarE != null) {
                                f6sVarE.d = new Function2() { // from class: thz
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                                        return Unit.a;
                                    }
                                };
                            }
                        }
                        i3 |= 196608;
                        function5 = function0;
                        i12 = i2 & 64;
                        if (i12 != 0) {
                            i3 |= 1572864;
                        } else if ((i & 1572864) == 0) {
                            if (wceVar2.j(function1)) {
                                i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i13 = 524288;
                            }
                            i3 |= i13;
                        }
                        if ((i & 12582912) == 0) {
                            int i110 = i3;
                            if (wceVar2.j(function3)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i14 = i110 | i16;
                        } else {
                            i14 = i3;
                        }
                        if ((i14 & 4793491) != 4793490) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar2.t0(i14 & 1, z)) {
                            if (i17 != 0) {
                                int i111 = i14;
                                o7lVar4 = l7l.b;
                                i15 = i111;
                            } else {
                                i15 = i14;
                                o7lVar4 = o7lVar2;
                            }
                            if (i4 != 0) {
                                f7 = 1.0f;
                            } else {
                                f7 = f3;
                            }
                            if (i6 != 0) {
                                f8 = 1.0f;
                            } else {
                                f8 = f4;
                            }
                            if (i8 != 0) {
                                function9 = null;
                            } else {
                                function9 = function4;
                            }
                            pk5Var = qk5.a;
                            if (i10 != 0) {
                                objO1 = wceVar2.o0();
                                if (objO1 == pk5Var) {
                                    objO1 = new e3z((byte) 12);
                                    wceVar2.R0(objO1);
                                }
                                function10 = (Function0) objO1;
                            } else {
                                function10 = function5;
                            }
                            if (i12 != 0) {
                                objO0 = wceVar2.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new e3z(HttpConstants.CR);
                                    wceVar2.R0(objO0);
                                }
                                function11 = (Function0) objO0;
                            } else {
                                function11 = function1;
                            }
                            uhl uhlVarD1 = ut3.d0(yhzVar.j, wceVar2, 0);
                            strB = yhzVar.g;
                            if (strB == null) {
                                wceVar2.F0(-903493707);
                                strB = yhzVar.b(wceVar2);
                            } else {
                                wceVar2.F0(-903494637);
                            }
                            wceVar2.w(false);
                            String str2 = strB;
                            int i23 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
                            int i24 = ((i15 >> 9) & 14) | 1572864;
                            int i25 = i15 >> 6;
                            wceVar = wceVar2;
                            d(str2, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD1.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i23, i24 | (i25 & 896) | (i25 & 7168) | (57344 & i25) | (i25 & 458752), 2048);
                            o7lVar3 = o7lVar4;
                            f5 = f7;
                            f6 = f8;
                            function6 = function9;
                            function7 = function10;
                            function8 = function11;
                        } else {
                            wceVar = wceVar2;
                            wceVar.w0();
                            o7lVar3 = o7lVar2;
                            f5 = f3;
                            f6 = f4;
                            function6 = function4;
                            function7 = function5;
                            function8 = function1;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new Function2() { // from class: thz
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i3 |= 24576;
                    function4 = function2;
                    i10 = i2 & 32;
                    if (i10 != 0) {
                        if ((196608 & i) == 0) {
                            function5 = function0;
                            if (wceVar2.j(function5)) {
                                i11 = 131072;
                            } else {
                                i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                            }
                            i3 |= i11;
                        }
                        i12 = i2 & 64;
                        if (i12 != 0) {
                            i3 |= 1572864;
                        } else if ((i & 1572864) == 0) {
                            if (wceVar2.j(function1)) {
                                i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i13 = 524288;
                            }
                            i3 |= i13;
                        }
                        if ((i & 12582912) == 0) {
                            int i112 = i3;
                            if (wceVar2.j(function3)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i14 = i112 | i16;
                        } else {
                            i14 = i3;
                        }
                        if ((i14 & 4793491) != 4793490) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar2.t0(i14 & 1, z)) {
                            if (i17 != 0) {
                                int i113 = i14;
                                o7lVar4 = l7l.b;
                                i15 = i113;
                            } else {
                                i15 = i14;
                                o7lVar4 = o7lVar2;
                            }
                            if (i4 != 0) {
                                f7 = 1.0f;
                            } else {
                                f7 = f3;
                            }
                            if (i6 != 0) {
                                f8 = 1.0f;
                            } else {
                                f8 = f4;
                            }
                            if (i8 != 0) {
                                function9 = null;
                            } else {
                                function9 = function4;
                            }
                            pk5Var = qk5.a;
                            if (i10 != 0) {
                                objO1 = wceVar2.o0();
                                if (objO1 == pk5Var) {
                                    objO1 = new e3z((byte) 12);
                                    wceVar2.R0(objO1);
                                }
                                function10 = (Function0) objO1;
                            } else {
                                function10 = function5;
                            }
                            if (i12 != 0) {
                                objO0 = wceVar2.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new e3z(HttpConstants.CR);
                                    wceVar2.R0(objO0);
                                }
                                function11 = (Function0) objO0;
                            } else {
                                function11 = function1;
                            }
                            uhl uhlVarD2 = ut3.d0(yhzVar.j, wceVar2, 0);
                            strB = yhzVar.g;
                            if (strB == null) {
                                wceVar2.F0(-903493707);
                                strB = yhzVar.b(wceVar2);
                            } else {
                                wceVar2.F0(-903494637);
                            }
                            wceVar2.w(false);
                            String str3 = strB;
                            int i26 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
                            int i27 = ((i15 >> 9) & 14) | 1572864;
                            int i28 = i15 >> 6;
                            wceVar = wceVar2;
                            d(str3, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD2.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i26, i27 | (i28 & 896) | (i28 & 7168) | (57344 & i28) | (i28 & 458752), 2048);
                            o7lVar3 = o7lVar4;
                            f5 = f7;
                            f6 = f8;
                            function6 = function9;
                            function7 = function10;
                            function8 = function11;
                        } else {
                            wceVar = wceVar2;
                            wceVar.w0();
                            o7lVar3 = o7lVar2;
                            f5 = f3;
                            f6 = f4;
                            function6 = function4;
                            function7 = function5;
                            function8 = function1;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new Function2() { // from class: thz
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i3 |= 196608;
                    function5 = function0;
                    i12 = i2 & 64;
                    if (i12 != 0) {
                        i3 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        if (wceVar2.j(function1)) {
                            i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i13 = 524288;
                        }
                        i3 |= i13;
                    }
                    if ((i & 12582912) == 0) {
                        int i114 = i3;
                        if (wceVar2.j(function3)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i14 = i114 | i16;
                    } else {
                        i14 = i3;
                    }
                    if ((i14 & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar2.t0(i14 & 1, z)) {
                        if (i17 != 0) {
                            int i115 = i14;
                            o7lVar4 = l7l.b;
                            i15 = i115;
                        } else {
                            i15 = i14;
                            o7lVar4 = o7lVar2;
                        }
                        if (i4 != 0) {
                            f7 = 1.0f;
                        } else {
                            f7 = f3;
                        }
                        if (i6 != 0) {
                            f8 = 1.0f;
                        } else {
                            f8 = f4;
                        }
                        if (i8 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        pk5Var = qk5.a;
                        if (i10 != 0) {
                            objO1 = wceVar2.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new e3z((byte) 12);
                                wceVar2.R0(objO1);
                            }
                            function10 = (Function0) objO1;
                        } else {
                            function10 = function5;
                        }
                        if (i12 != 0) {
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new e3z(HttpConstants.CR);
                                wceVar2.R0(objO0);
                            }
                            function11 = (Function0) objO0;
                        } else {
                            function11 = function1;
                        }
                        uhl uhlVarD3 = ut3.d0(yhzVar.j, wceVar2, 0);
                        strB = yhzVar.g;
                        if (strB == null) {
                            wceVar2.F0(-903493707);
                            strB = yhzVar.b(wceVar2);
                        } else {
                            wceVar2.F0(-903494637);
                        }
                        wceVar2.w(false);
                        String str4 = strB;
                        int i29 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
                        int i210 = ((i15 >> 9) & 14) | 1572864;
                        int i211 = i15 >> 6;
                        wceVar = wceVar2;
                        d(str4, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD3.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i29, i210 | (i211 & 896) | (i211 & 7168) | (57344 & i211) | (i211 & 458752), 2048);
                        o7lVar3 = o7lVar4;
                        f5 = f7;
                        f6 = f8;
                        function6 = function9;
                        function7 = function10;
                        function8 = function11;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        o7lVar3 = o7lVar2;
                        f5 = f3;
                        f6 = f4;
                        function6 = function4;
                        function7 = function5;
                        function8 = function1;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: thz
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                                return Unit.a;
                            }
                        };
                    }
                }
                i3 |= 3072;
                f4 = f2;
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        function4 = function2;
                        if (wceVar2.j(function4)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 32;
                    if (i10 != 0) {
                        if ((196608 & i) == 0) {
                            function5 = function0;
                            if (wceVar2.j(function5)) {
                                i11 = 131072;
                            } else {
                                i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                            }
                            i3 |= i11;
                        }
                        i12 = i2 & 64;
                        if (i12 != 0) {
                            i3 |= 1572864;
                        } else if ((i & 1572864) == 0) {
                            if (wceVar2.j(function1)) {
                                i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i13 = 524288;
                            }
                            i3 |= i13;
                        }
                        if ((i & 12582912) == 0) {
                            int i116 = i3;
                            if (wceVar2.j(function3)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i14 = i116 | i16;
                        } else {
                            i14 = i3;
                        }
                        if ((i14 & 4793491) != 4793490) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar2.t0(i14 & 1, z)) {
                            if (i17 != 0) {
                                int i117 = i14;
                                o7lVar4 = l7l.b;
                                i15 = i117;
                            } else {
                                i15 = i14;
                                o7lVar4 = o7lVar2;
                            }
                            if (i4 != 0) {
                                f7 = 1.0f;
                            } else {
                                f7 = f3;
                            }
                            if (i6 != 0) {
                                f8 = 1.0f;
                            } else {
                                f8 = f4;
                            }
                            if (i8 != 0) {
                                function9 = null;
                            } else {
                                function9 = function4;
                            }
                            pk5Var = qk5.a;
                            if (i10 != 0) {
                                objO1 = wceVar2.o0();
                                if (objO1 == pk5Var) {
                                    objO1 = new e3z((byte) 12);
                                    wceVar2.R0(objO1);
                                }
                                function10 = (Function0) objO1;
                            } else {
                                function10 = function5;
                            }
                            if (i12 != 0) {
                                objO0 = wceVar2.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new e3z(HttpConstants.CR);
                                    wceVar2.R0(objO0);
                                }
                                function11 = (Function0) objO0;
                            } else {
                                function11 = function1;
                            }
                            uhl uhlVarD4 = ut3.d0(yhzVar.j, wceVar2, 0);
                            strB = yhzVar.g;
                            if (strB == null) {
                                wceVar2.F0(-903493707);
                                strB = yhzVar.b(wceVar2);
                            } else {
                                wceVar2.F0(-903494637);
                            }
                            wceVar2.w(false);
                            String str5 = strB;
                            int i212 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
                            int i213 = ((i15 >> 9) & 14) | 1572864;
                            int i214 = i15 >> 6;
                            wceVar = wceVar2;
                            d(str5, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD4.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i212, i213 | (i214 & 896) | (i214 & 7168) | (57344 & i214) | (i214 & 458752), 2048);
                            o7lVar3 = o7lVar4;
                            f5 = f7;
                            f6 = f8;
                            function6 = function9;
                            function7 = function10;
                            function8 = function11;
                        } else {
                            wceVar = wceVar2;
                            wceVar.w0();
                            o7lVar3 = o7lVar2;
                            f5 = f3;
                            f6 = f4;
                            function6 = function4;
                            function7 = function5;
                            function8 = function1;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new Function2() { // from class: thz
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i3 |= 196608;
                    function5 = function0;
                    i12 = i2 & 64;
                    if (i12 != 0) {
                        i3 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        if (wceVar2.j(function1)) {
                            i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i13 = 524288;
                        }
                        i3 |= i13;
                    }
                    if ((i & 12582912) == 0) {
                        int i118 = i3;
                        if (wceVar2.j(function3)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i14 = i118 | i16;
                    } else {
                        i14 = i3;
                    }
                    if ((i14 & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar2.t0(i14 & 1, z)) {
                        if (i17 != 0) {
                            int i119 = i14;
                            o7lVar4 = l7l.b;
                            i15 = i119;
                        } else {
                            i15 = i14;
                            o7lVar4 = o7lVar2;
                        }
                        if (i4 != 0) {
                            f7 = 1.0f;
                        } else {
                            f7 = f3;
                        }
                        if (i6 != 0) {
                            f8 = 1.0f;
                        } else {
                            f8 = f4;
                        }
                        if (i8 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        pk5Var = qk5.a;
                        if (i10 != 0) {
                            objO1 = wceVar2.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new e3z((byte) 12);
                                wceVar2.R0(objO1);
                            }
                            function10 = (Function0) objO1;
                        } else {
                            function10 = function5;
                        }
                        if (i12 != 0) {
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new e3z(HttpConstants.CR);
                                wceVar2.R0(objO0);
                            }
                            function11 = (Function0) objO0;
                        } else {
                            function11 = function1;
                        }
                        uhl uhlVarD5 = ut3.d0(yhzVar.j, wceVar2, 0);
                        strB = yhzVar.g;
                        if (strB == null) {
                            wceVar2.F0(-903493707);
                            strB = yhzVar.b(wceVar2);
                        } else {
                            wceVar2.F0(-903494637);
                        }
                        wceVar2.w(false);
                        String str6 = strB;
                        int i215 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
                        int i216 = ((i15 >> 9) & 14) | 1572864;
                        int i217 = i15 >> 6;
                        wceVar = wceVar2;
                        d(str6, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD5.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i215, i216 | (i217 & 896) | (i217 & 7168) | (57344 & i217) | (i217 & 458752), 2048);
                        o7lVar3 = o7lVar4;
                        f5 = f7;
                        f6 = f8;
                        function6 = function9;
                        function7 = function10;
                        function8 = function11;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        o7lVar3 = o7lVar2;
                        f5 = f3;
                        f6 = f4;
                        function6 = function4;
                        function7 = function5;
                        function8 = function1;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: thz
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                                return Unit.a;
                            }
                        };
                    }
                }
                i3 |= 24576;
                function4 = function2;
                i10 = i2 & 32;
                if (i10 != 0) {
                    if ((196608 & i) == 0) {
                        function5 = function0;
                        if (wceVar2.j(function5)) {
                            i11 = 131072;
                        } else {
                            i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i3 |= i11;
                    }
                    i12 = i2 & 64;
                    if (i12 != 0) {
                        i3 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        if (wceVar2.j(function1)) {
                            i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i13 = 524288;
                        }
                        i3 |= i13;
                    }
                    if ((i & 12582912) == 0) {
                        int i1110 = i3;
                        if (wceVar2.j(function3)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i14 = i1110 | i16;
                    } else {
                        i14 = i3;
                    }
                    if ((i14 & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar2.t0(i14 & 1, z)) {
                        if (i17 != 0) {
                            int i1111 = i14;
                            o7lVar4 = l7l.b;
                            i15 = i1111;
                        } else {
                            i15 = i14;
                            o7lVar4 = o7lVar2;
                        }
                        if (i4 != 0) {
                            f7 = 1.0f;
                        } else {
                            f7 = f3;
                        }
                        if (i6 != 0) {
                            f8 = 1.0f;
                        } else {
                            f8 = f4;
                        }
                        if (i8 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        pk5Var = qk5.a;
                        if (i10 != 0) {
                            objO1 = wceVar2.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new e3z((byte) 12);
                                wceVar2.R0(objO1);
                            }
                            function10 = (Function0) objO1;
                        } else {
                            function10 = function5;
                        }
                        if (i12 != 0) {
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new e3z(HttpConstants.CR);
                                wceVar2.R0(objO0);
                            }
                            function11 = (Function0) objO0;
                        } else {
                            function11 = function1;
                        }
                        uhl uhlVarD6 = ut3.d0(yhzVar.j, wceVar2, 0);
                        strB = yhzVar.g;
                        if (strB == null) {
                            wceVar2.F0(-903493707);
                            strB = yhzVar.b(wceVar2);
                        } else {
                            wceVar2.F0(-903494637);
                        }
                        wceVar2.w(false);
                        String str7 = strB;
                        int i218 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
                        int i219 = ((i15 >> 9) & 14) | 1572864;
                        int i2110 = i15 >> 6;
                        wceVar = wceVar2;
                        d(str7, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD6.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i218, i219 | (i2110 & 896) | (i2110 & 7168) | (57344 & i2110) | (i2110 & 458752), 2048);
                        o7lVar3 = o7lVar4;
                        f5 = f7;
                        f6 = f8;
                        function6 = function9;
                        function7 = function10;
                        function8 = function11;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        o7lVar3 = o7lVar2;
                        f5 = f3;
                        f6 = f4;
                        function6 = function4;
                        function7 = function5;
                        function8 = function1;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: thz
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                                return Unit.a;
                            }
                        };
                    }
                }
                i3 |= 196608;
                function5 = function0;
                i12 = i2 & 64;
                if (i12 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (wceVar2.j(function1)) {
                        i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i13 = 524288;
                    }
                    i3 |= i13;
                }
                if ((i & 12582912) == 0) {
                    int i1112 = i3;
                    if (wceVar2.j(function3)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i14 = i1112 | i16;
                } else {
                    i14 = i3;
                }
                if ((i14 & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar2.t0(i14 & 1, z)) {
                    if (i17 != 0) {
                        int i1113 = i14;
                        o7lVar4 = l7l.b;
                        i15 = i1113;
                    } else {
                        i15 = i14;
                        o7lVar4 = o7lVar2;
                    }
                    if (i4 != 0) {
                        f7 = 1.0f;
                    } else {
                        f7 = f3;
                    }
                    if (i6 != 0) {
                        f8 = 1.0f;
                    } else {
                        f8 = f4;
                    }
                    if (i8 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    pk5Var = qk5.a;
                    if (i10 != 0) {
                        objO1 = wceVar2.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new e3z((byte) 12);
                            wceVar2.R0(objO1);
                        }
                        function10 = (Function0) objO1;
                    } else {
                        function10 = function5;
                    }
                    if (i12 != 0) {
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new e3z(HttpConstants.CR);
                            wceVar2.R0(objO0);
                        }
                        function11 = (Function0) objO0;
                    } else {
                        function11 = function1;
                    }
                    uhl uhlVarD7 = ut3.d0(yhzVar.j, wceVar2, 0);
                    strB = yhzVar.g;
                    if (strB == null) {
                        wceVar2.F0(-903493707);
                        strB = yhzVar.b(wceVar2);
                    } else {
                        wceVar2.F0(-903494637);
                    }
                    wceVar2.w(false);
                    String str8 = strB;
                    int i2111 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
                    int i2112 = ((i15 >> 9) & 14) | 1572864;
                    int i2113 = i15 >> 6;
                    wceVar = wceVar2;
                    d(str8, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD7.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i2111, i2112 | (i2113 & 896) | (i2113 & 7168) | (57344 & i2113) | (i2113 & 458752), 2048);
                    o7lVar3 = o7lVar4;
                    f5 = f7;
                    f6 = f8;
                    function6 = function9;
                    function7 = function10;
                    function8 = function11;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    f5 = f3;
                    f6 = f4;
                    function6 = function4;
                    function7 = function5;
                    function8 = function1;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: thz
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 384;
            f3 = f;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    f4 = f2;
                    if (wceVar2.e(f4)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        function4 = function2;
                        if (wceVar2.j(function4)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 32;
                    if (i10 != 0) {
                        if ((196608 & i) == 0) {
                            function5 = function0;
                            if (wceVar2.j(function5)) {
                                i11 = 131072;
                            } else {
                                i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                            }
                            i3 |= i11;
                        }
                        i12 = i2 & 64;
                        if (i12 != 0) {
                            i3 |= 1572864;
                        } else if ((i & 1572864) == 0) {
                            if (wceVar2.j(function1)) {
                                i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i13 = 524288;
                            }
                            i3 |= i13;
                        }
                        if ((i & 12582912) == 0) {
                            int i1114 = i3;
                            if (wceVar2.j(function3)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i14 = i1114 | i16;
                        } else {
                            i14 = i3;
                        }
                        if ((i14 & 4793491) != 4793490) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar2.t0(i14 & 1, z)) {
                            if (i17 != 0) {
                                int i1115 = i14;
                                o7lVar4 = l7l.b;
                                i15 = i1115;
                            } else {
                                i15 = i14;
                                o7lVar4 = o7lVar2;
                            }
                            if (i4 != 0) {
                                f7 = 1.0f;
                            } else {
                                f7 = f3;
                            }
                            if (i6 != 0) {
                                f8 = 1.0f;
                            } else {
                                f8 = f4;
                            }
                            if (i8 != 0) {
                                function9 = null;
                            } else {
                                function9 = function4;
                            }
                            pk5Var = qk5.a;
                            if (i10 != 0) {
                                objO1 = wceVar2.o0();
                                if (objO1 == pk5Var) {
                                    objO1 = new e3z((byte) 12);
                                    wceVar2.R0(objO1);
                                }
                                function10 = (Function0) objO1;
                            } else {
                                function10 = function5;
                            }
                            if (i12 != 0) {
                                objO0 = wceVar2.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new e3z(HttpConstants.CR);
                                    wceVar2.R0(objO0);
                                }
                                function11 = (Function0) objO0;
                            } else {
                                function11 = function1;
                            }
                            uhl uhlVarD8 = ut3.d0(yhzVar.j, wceVar2, 0);
                            strB = yhzVar.g;
                            if (strB == null) {
                                wceVar2.F0(-903493707);
                                strB = yhzVar.b(wceVar2);
                            } else {
                                wceVar2.F0(-903494637);
                            }
                            wceVar2.w(false);
                            String str9 = strB;
                            int i2114 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
                            int i2115 = ((i15 >> 9) & 14) | 1572864;
                            int i2116 = i15 >> 6;
                            wceVar = wceVar2;
                            d(str9, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD8.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i2114, i2115 | (i2116 & 896) | (i2116 & 7168) | (57344 & i2116) | (i2116 & 458752), 2048);
                            o7lVar3 = o7lVar4;
                            f5 = f7;
                            f6 = f8;
                            function6 = function9;
                            function7 = function10;
                            function8 = function11;
                        } else {
                            wceVar = wceVar2;
                            wceVar.w0();
                            o7lVar3 = o7lVar2;
                            f5 = f3;
                            f6 = f4;
                            function6 = function4;
                            function7 = function5;
                            function8 = function1;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new Function2() { // from class: thz
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i3 |= 196608;
                    function5 = function0;
                    i12 = i2 & 64;
                    if (i12 != 0) {
                        i3 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        if (wceVar2.j(function1)) {
                            i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i13 = 524288;
                        }
                        i3 |= i13;
                    }
                    if ((i & 12582912) == 0) {
                        int i1116 = i3;
                        if (wceVar2.j(function3)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i14 = i1116 | i16;
                    } else {
                        i14 = i3;
                    }
                    if ((i14 & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar2.t0(i14 & 1, z)) {
                        if (i17 != 0) {
                            int i1117 = i14;
                            o7lVar4 = l7l.b;
                            i15 = i1117;
                        } else {
                            i15 = i14;
                            o7lVar4 = o7lVar2;
                        }
                        if (i4 != 0) {
                            f7 = 1.0f;
                        } else {
                            f7 = f3;
                        }
                        if (i6 != 0) {
                            f8 = 1.0f;
                        } else {
                            f8 = f4;
                        }
                        if (i8 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        pk5Var = qk5.a;
                        if (i10 != 0) {
                            objO1 = wceVar2.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new e3z((byte) 12);
                                wceVar2.R0(objO1);
                            }
                            function10 = (Function0) objO1;
                        } else {
                            function10 = function5;
                        }
                        if (i12 != 0) {
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new e3z(HttpConstants.CR);
                                wceVar2.R0(objO0);
                            }
                            function11 = (Function0) objO0;
                        } else {
                            function11 = function1;
                        }
                        uhl uhlVarD9 = ut3.d0(yhzVar.j, wceVar2, 0);
                        strB = yhzVar.g;
                        if (strB == null) {
                            wceVar2.F0(-903493707);
                            strB = yhzVar.b(wceVar2);
                        } else {
                            wceVar2.F0(-903494637);
                        }
                        wceVar2.w(false);
                        String str10 = strB;
                        int i2117 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
                        int i2118 = ((i15 >> 9) & 14) | 1572864;
                        int i2119 = i15 >> 6;
                        wceVar = wceVar2;
                        d(str10, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD9.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i2117, i2118 | (i2119 & 896) | (i2119 & 7168) | (57344 & i2119) | (i2119 & 458752), 2048);
                        o7lVar3 = o7lVar4;
                        f5 = f7;
                        f6 = f8;
                        function6 = function9;
                        function7 = function10;
                        function8 = function11;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        o7lVar3 = o7lVar2;
                        f5 = f3;
                        f6 = f4;
                        function6 = function4;
                        function7 = function5;
                        function8 = function1;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: thz
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                                return Unit.a;
                            }
                        };
                    }
                }
                i3 |= 24576;
                function4 = function2;
                i10 = i2 & 32;
                if (i10 != 0) {
                    if ((196608 & i) == 0) {
                        function5 = function0;
                        if (wceVar2.j(function5)) {
                            i11 = 131072;
                        } else {
                            i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i3 |= i11;
                    }
                    i12 = i2 & 64;
                    if (i12 != 0) {
                        i3 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        if (wceVar2.j(function1)) {
                            i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i13 = 524288;
                        }
                        i3 |= i13;
                    }
                    if ((i & 12582912) == 0) {
                        int i1118 = i3;
                        if (wceVar2.j(function3)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i14 = i1118 | i16;
                    } else {
                        i14 = i3;
                    }
                    if ((i14 & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar2.t0(i14 & 1, z)) {
                        if (i17 != 0) {
                            int i1119 = i14;
                            o7lVar4 = l7l.b;
                            i15 = i1119;
                        } else {
                            i15 = i14;
                            o7lVar4 = o7lVar2;
                        }
                        if (i4 != 0) {
                            f7 = 1.0f;
                        } else {
                            f7 = f3;
                        }
                        if (i6 != 0) {
                            f8 = 1.0f;
                        } else {
                            f8 = f4;
                        }
                        if (i8 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        pk5Var = qk5.a;
                        if (i10 != 0) {
                            objO1 = wceVar2.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new e3z((byte) 12);
                                wceVar2.R0(objO1);
                            }
                            function10 = (Function0) objO1;
                        } else {
                            function10 = function5;
                        }
                        if (i12 != 0) {
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new e3z(HttpConstants.CR);
                                wceVar2.R0(objO0);
                            }
                            function11 = (Function0) objO0;
                        } else {
                            function11 = function1;
                        }
                        uhl uhlVarD10 = ut3.d0(yhzVar.j, wceVar2, 0);
                        strB = yhzVar.g;
                        if (strB == null) {
                            wceVar2.F0(-903493707);
                            strB = yhzVar.b(wceVar2);
                        } else {
                            wceVar2.F0(-903494637);
                        }
                        wceVar2.w(false);
                        String str11 = strB;
                        int i21110 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
                        int i21111 = ((i15 >> 9) & 14) | 1572864;
                        int i21112 = i15 >> 6;
                        wceVar = wceVar2;
                        d(str11, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD10.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i21110, i21111 | (i21112 & 896) | (i21112 & 7168) | (57344 & i21112) | (i21112 & 458752), 2048);
                        o7lVar3 = o7lVar4;
                        f5 = f7;
                        f6 = f8;
                        function6 = function9;
                        function7 = function10;
                        function8 = function11;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        o7lVar3 = o7lVar2;
                        f5 = f3;
                        f6 = f4;
                        function6 = function4;
                        function7 = function5;
                        function8 = function1;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: thz
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                                return Unit.a;
                            }
                        };
                    }
                }
                i3 |= 196608;
                function5 = function0;
                i12 = i2 & 64;
                if (i12 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (wceVar2.j(function1)) {
                        i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i13 = 524288;
                    }
                    i3 |= i13;
                }
                if ((i & 12582912) == 0) {
                    int i11110 = i3;
                    if (wceVar2.j(function3)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i14 = i11110 | i16;
                } else {
                    i14 = i3;
                }
                if ((i14 & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar2.t0(i14 & 1, z)) {
                    if (i17 != 0) {
                        int i11111 = i14;
                        o7lVar4 = l7l.b;
                        i15 = i11111;
                    } else {
                        i15 = i14;
                        o7lVar4 = o7lVar2;
                    }
                    if (i4 != 0) {
                        f7 = 1.0f;
                    } else {
                        f7 = f3;
                    }
                    if (i6 != 0) {
                        f8 = 1.0f;
                    } else {
                        f8 = f4;
                    }
                    if (i8 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    pk5Var = qk5.a;
                    if (i10 != 0) {
                        objO1 = wceVar2.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new e3z((byte) 12);
                            wceVar2.R0(objO1);
                        }
                        function10 = (Function0) objO1;
                    } else {
                        function10 = function5;
                    }
                    if (i12 != 0) {
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new e3z(HttpConstants.CR);
                            wceVar2.R0(objO0);
                        }
                        function11 = (Function0) objO0;
                    } else {
                        function11 = function1;
                    }
                    uhl uhlVarD11 = ut3.d0(yhzVar.j, wceVar2, 0);
                    strB = yhzVar.g;
                    if (strB == null) {
                        wceVar2.F0(-903493707);
                        strB = yhzVar.b(wceVar2);
                    } else {
                        wceVar2.F0(-903494637);
                    }
                    wceVar2.w(false);
                    String str12 = strB;
                    int i21113 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
                    int i21114 = ((i15 >> 9) & 14) | 1572864;
                    int i21115 = i15 >> 6;
                    wceVar = wceVar2;
                    d(str12, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD11.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i21113, i21114 | (i21115 & 896) | (i21115 & 7168) | (57344 & i21115) | (i21115 & 458752), 2048);
                    o7lVar3 = o7lVar4;
                    f5 = f7;
                    f6 = f8;
                    function6 = function9;
                    function7 = function10;
                    function8 = function11;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    f5 = f3;
                    f6 = f4;
                    function6 = function4;
                    function7 = function5;
                    function8 = function1;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: thz
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 3072;
            f4 = f2;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    function4 = function2;
                    if (wceVar2.j(function4)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 32;
                if (i10 != 0) {
                    if ((196608 & i) == 0) {
                        function5 = function0;
                        if (wceVar2.j(function5)) {
                            i11 = 131072;
                        } else {
                            i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i3 |= i11;
                    }
                    i12 = i2 & 64;
                    if (i12 != 0) {
                        i3 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        if (wceVar2.j(function1)) {
                            i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i13 = 524288;
                        }
                        i3 |= i13;
                    }
                    if ((i & 12582912) == 0) {
                        int i11112 = i3;
                        if (wceVar2.j(function3)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i14 = i11112 | i16;
                    } else {
                        i14 = i3;
                    }
                    if ((i14 & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar2.t0(i14 & 1, z)) {
                        if (i17 != 0) {
                            int i11113 = i14;
                            o7lVar4 = l7l.b;
                            i15 = i11113;
                        } else {
                            i15 = i14;
                            o7lVar4 = o7lVar2;
                        }
                        if (i4 != 0) {
                            f7 = 1.0f;
                        } else {
                            f7 = f3;
                        }
                        if (i6 != 0) {
                            f8 = 1.0f;
                        } else {
                            f8 = f4;
                        }
                        if (i8 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        pk5Var = qk5.a;
                        if (i10 != 0) {
                            objO1 = wceVar2.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new e3z((byte) 12);
                                wceVar2.R0(objO1);
                            }
                            function10 = (Function0) objO1;
                        } else {
                            function10 = function5;
                        }
                        if (i12 != 0) {
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new e3z(HttpConstants.CR);
                                wceVar2.R0(objO0);
                            }
                            function11 = (Function0) objO0;
                        } else {
                            function11 = function1;
                        }
                        uhl uhlVarD12 = ut3.d0(yhzVar.j, wceVar2, 0);
                        strB = yhzVar.g;
                        if (strB == null) {
                            wceVar2.F0(-903493707);
                            strB = yhzVar.b(wceVar2);
                        } else {
                            wceVar2.F0(-903494637);
                        }
                        wceVar2.w(false);
                        String str13 = strB;
                        int i21116 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
                        int i21117 = ((i15 >> 9) & 14) | 1572864;
                        int i21118 = i15 >> 6;
                        wceVar = wceVar2;
                        d(str13, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD12.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i21116, i21117 | (i21118 & 896) | (i21118 & 7168) | (57344 & i21118) | (i21118 & 458752), 2048);
                        o7lVar3 = o7lVar4;
                        f5 = f7;
                        f6 = f8;
                        function6 = function9;
                        function7 = function10;
                        function8 = function11;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        o7lVar3 = o7lVar2;
                        f5 = f3;
                        f6 = f4;
                        function6 = function4;
                        function7 = function5;
                        function8 = function1;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: thz
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                                return Unit.a;
                            }
                        };
                    }
                }
                i3 |= 196608;
                function5 = function0;
                i12 = i2 & 64;
                if (i12 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (wceVar2.j(function1)) {
                        i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i13 = 524288;
                    }
                    i3 |= i13;
                }
                if ((i & 12582912) == 0) {
                    int i11114 = i3;
                    if (wceVar2.j(function3)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i14 = i11114 | i16;
                } else {
                    i14 = i3;
                }
                if ((i14 & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar2.t0(i14 & 1, z)) {
                    if (i17 != 0) {
                        int i11115 = i14;
                        o7lVar4 = l7l.b;
                        i15 = i11115;
                    } else {
                        i15 = i14;
                        o7lVar4 = o7lVar2;
                    }
                    if (i4 != 0) {
                        f7 = 1.0f;
                    } else {
                        f7 = f3;
                    }
                    if (i6 != 0) {
                        f8 = 1.0f;
                    } else {
                        f8 = f4;
                    }
                    if (i8 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    pk5Var = qk5.a;
                    if (i10 != 0) {
                        objO1 = wceVar2.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new e3z((byte) 12);
                            wceVar2.R0(objO1);
                        }
                        function10 = (Function0) objO1;
                    } else {
                        function10 = function5;
                    }
                    if (i12 != 0) {
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new e3z(HttpConstants.CR);
                            wceVar2.R0(objO0);
                        }
                        function11 = (Function0) objO0;
                    } else {
                        function11 = function1;
                    }
                    uhl uhlVarD13 = ut3.d0(yhzVar.j, wceVar2, 0);
                    strB = yhzVar.g;
                    if (strB == null) {
                        wceVar2.F0(-903493707);
                        strB = yhzVar.b(wceVar2);
                    } else {
                        wceVar2.F0(-903494637);
                    }
                    wceVar2.w(false);
                    String str14 = strB;
                    int i21119 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
                    int i211110 = ((i15 >> 9) & 14) | 1572864;
                    int i211111 = i15 >> 6;
                    wceVar = wceVar2;
                    d(str14, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD13.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i21119, i211110 | (i211111 & 896) | (i211111 & 7168) | (57344 & i211111) | (i211111 & 458752), 2048);
                    o7lVar3 = o7lVar4;
                    f5 = f7;
                    f6 = f8;
                    function6 = function9;
                    function7 = function10;
                    function8 = function11;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    f5 = f3;
                    f6 = f4;
                    function6 = function4;
                    function7 = function5;
                    function8 = function1;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: thz
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 24576;
            function4 = function2;
            i10 = i2 & 32;
            if (i10 != 0) {
                if ((196608 & i) == 0) {
                    function5 = function0;
                    if (wceVar2.j(function5)) {
                        i11 = 131072;
                    } else {
                        i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i3 |= i11;
                }
                i12 = i2 & 64;
                if (i12 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (wceVar2.j(function1)) {
                        i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i13 = 524288;
                    }
                    i3 |= i13;
                }
                if ((i & 12582912) == 0) {
                    int i11116 = i3;
                    if (wceVar2.j(function3)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i14 = i11116 | i16;
                } else {
                    i14 = i3;
                }
                if ((i14 & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar2.t0(i14 & 1, z)) {
                    if (i17 != 0) {
                        int i11117 = i14;
                        o7lVar4 = l7l.b;
                        i15 = i11117;
                    } else {
                        i15 = i14;
                        o7lVar4 = o7lVar2;
                    }
                    if (i4 != 0) {
                        f7 = 1.0f;
                    } else {
                        f7 = f3;
                    }
                    if (i6 != 0) {
                        f8 = 1.0f;
                    } else {
                        f8 = f4;
                    }
                    if (i8 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    pk5Var = qk5.a;
                    if (i10 != 0) {
                        objO1 = wceVar2.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new e3z((byte) 12);
                            wceVar2.R0(objO1);
                        }
                        function10 = (Function0) objO1;
                    } else {
                        function10 = function5;
                    }
                    if (i12 != 0) {
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new e3z(HttpConstants.CR);
                            wceVar2.R0(objO0);
                        }
                        function11 = (Function0) objO0;
                    } else {
                        function11 = function1;
                    }
                    uhl uhlVarD14 = ut3.d0(yhzVar.j, wceVar2, 0);
                    strB = yhzVar.g;
                    if (strB == null) {
                        wceVar2.F0(-903493707);
                        strB = yhzVar.b(wceVar2);
                    } else {
                        wceVar2.F0(-903494637);
                    }
                    wceVar2.w(false);
                    String str15 = strB;
                    int i211112 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
                    int i211113 = ((i15 >> 9) & 14) | 1572864;
                    int i211114 = i15 >> 6;
                    wceVar = wceVar2;
                    d(str15, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD14.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i211112, i211113 | (i211114 & 896) | (i211114 & 7168) | (57344 & i211114) | (i211114 & 458752), 2048);
                    o7lVar3 = o7lVar4;
                    f5 = f7;
                    f6 = f8;
                    function6 = function9;
                    function7 = function10;
                    function8 = function11;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    f5 = f3;
                    f6 = f4;
                    function6 = function4;
                    function7 = function5;
                    function8 = function1;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: thz
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 196608;
            function5 = function0;
            i12 = i2 & 64;
            if (i12 != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (wceVar2.j(function1)) {
                    i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i13 = 524288;
                }
                i3 |= i13;
            }
            if ((i & 12582912) == 0) {
                int i11118 = i3;
                if (wceVar2.j(function3)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i14 = i11118 | i16;
            } else {
                i14 = i3;
            }
            if ((i14 & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i14 & 1, z)) {
                if (i17 != 0) {
                    int i11119 = i14;
                    o7lVar4 = l7l.b;
                    i15 = i11119;
                } else {
                    i15 = i14;
                    o7lVar4 = o7lVar2;
                }
                if (i4 != 0) {
                    f7 = 1.0f;
                } else {
                    f7 = f3;
                }
                if (i6 != 0) {
                    f8 = 1.0f;
                } else {
                    f8 = f4;
                }
                if (i8 != 0) {
                    function9 = null;
                } else {
                    function9 = function4;
                }
                pk5Var = qk5.a;
                if (i10 != 0) {
                    objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new e3z((byte) 12);
                        wceVar2.R0(objO1);
                    }
                    function10 = (Function0) objO1;
                } else {
                    function10 = function5;
                }
                if (i12 != 0) {
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new e3z(HttpConstants.CR);
                        wceVar2.R0(objO0);
                    }
                    function11 = (Function0) objO0;
                } else {
                    function11 = function1;
                }
                uhl uhlVarD15 = ut3.d0(yhzVar.j, wceVar2, 0);
                strB = yhzVar.g;
                if (strB == null) {
                    wceVar2.F0(-903493707);
                    strB = yhzVar.b(wceVar2);
                } else {
                    wceVar2.F0(-903494637);
                }
                wceVar2.w(false);
                String str16 = strB;
                int i211115 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
                int i211116 = ((i15 >> 9) & 14) | 1572864;
                int i211117 = i15 >> 6;
                wceVar = wceVar2;
                d(str16, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD15.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i211115, i211116 | (i211117 & 896) | (i211117 & 7168) | (57344 & i211117) | (i211117 & 458752), 2048);
                o7lVar3 = o7lVar4;
                f5 = f7;
                f6 = f8;
                function6 = function9;
                function7 = function10;
                function8 = function11;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                o7lVar3 = o7lVar2;
                f5 = f3;
                f6 = f4;
                function6 = function4;
                function7 = function5;
                function8 = function1;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: thz
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 48;
        o7lVar2 = o7lVar;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                f3 = f;
                if (wceVar2.e(f3)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    f4 = f2;
                    if (wceVar2.e(f4)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        function4 = function2;
                        if (wceVar2.j(function4)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 32;
                    if (i10 != 0) {
                        if ((196608 & i) == 0) {
                            function5 = function0;
                            if (wceVar2.j(function5)) {
                                i11 = 131072;
                            } else {
                                i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                            }
                            i3 |= i11;
                        }
                        i12 = i2 & 64;
                        if (i12 != 0) {
                            i3 |= 1572864;
                        } else if ((i & 1572864) == 0) {
                            if (wceVar2.j(function1)) {
                                i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i13 = 524288;
                            }
                            i3 |= i13;
                        }
                        if ((i & 12582912) == 0) {
                            int i111110 = i3;
                            if (wceVar2.j(function3)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i14 = i111110 | i16;
                        } else {
                            i14 = i3;
                        }
                        if ((i14 & 4793491) != 4793490) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar2.t0(i14 & 1, z)) {
                            if (i17 != 0) {
                                int i111111 = i14;
                                o7lVar4 = l7l.b;
                                i15 = i111111;
                            } else {
                                i15 = i14;
                                o7lVar4 = o7lVar2;
                            }
                            if (i4 != 0) {
                                f7 = 1.0f;
                            } else {
                                f7 = f3;
                            }
                            if (i6 != 0) {
                                f8 = 1.0f;
                            } else {
                                f8 = f4;
                            }
                            if (i8 != 0) {
                                function9 = null;
                            } else {
                                function9 = function4;
                            }
                            pk5Var = qk5.a;
                            if (i10 != 0) {
                                objO1 = wceVar2.o0();
                                if (objO1 == pk5Var) {
                                    objO1 = new e3z((byte) 12);
                                    wceVar2.R0(objO1);
                                }
                                function10 = (Function0) objO1;
                            } else {
                                function10 = function5;
                            }
                            if (i12 != 0) {
                                objO0 = wceVar2.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new e3z(HttpConstants.CR);
                                    wceVar2.R0(objO0);
                                }
                                function11 = (Function0) objO0;
                            } else {
                                function11 = function1;
                            }
                            uhl uhlVarD16 = ut3.d0(yhzVar.j, wceVar2, 0);
                            strB = yhzVar.g;
                            if (strB == null) {
                                wceVar2.F0(-903493707);
                                strB = yhzVar.b(wceVar2);
                            } else {
                                wceVar2.F0(-903494637);
                            }
                            wceVar2.w(false);
                            String str17 = strB;
                            int i211118 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
                            int i211119 = ((i15 >> 9) & 14) | 1572864;
                            int i2111110 = i15 >> 6;
                            wceVar = wceVar2;
                            d(str17, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD16.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i211118, i211119 | (i2111110 & 896) | (i2111110 & 7168) | (57344 & i2111110) | (i2111110 & 458752), 2048);
                            o7lVar3 = o7lVar4;
                            f5 = f7;
                            f6 = f8;
                            function6 = function9;
                            function7 = function10;
                            function8 = function11;
                        } else {
                            wceVar = wceVar2;
                            wceVar.w0();
                            o7lVar3 = o7lVar2;
                            f5 = f3;
                            f6 = f4;
                            function6 = function4;
                            function7 = function5;
                            function8 = function1;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new Function2() { // from class: thz
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i3 |= 196608;
                    function5 = function0;
                    i12 = i2 & 64;
                    if (i12 != 0) {
                        i3 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        if (wceVar2.j(function1)) {
                            i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i13 = 524288;
                        }
                        i3 |= i13;
                    }
                    if ((i & 12582912) == 0) {
                        int i111112 = i3;
                        if (wceVar2.j(function3)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i14 = i111112 | i16;
                    } else {
                        i14 = i3;
                    }
                    if ((i14 & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar2.t0(i14 & 1, z)) {
                        if (i17 != 0) {
                            int i111113 = i14;
                            o7lVar4 = l7l.b;
                            i15 = i111113;
                        } else {
                            i15 = i14;
                            o7lVar4 = o7lVar2;
                        }
                        if (i4 != 0) {
                            f7 = 1.0f;
                        } else {
                            f7 = f3;
                        }
                        if (i6 != 0) {
                            f8 = 1.0f;
                        } else {
                            f8 = f4;
                        }
                        if (i8 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        pk5Var = qk5.a;
                        if (i10 != 0) {
                            objO1 = wceVar2.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new e3z((byte) 12);
                                wceVar2.R0(objO1);
                            }
                            function10 = (Function0) objO1;
                        } else {
                            function10 = function5;
                        }
                        if (i12 != 0) {
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new e3z(HttpConstants.CR);
                                wceVar2.R0(objO0);
                            }
                            function11 = (Function0) objO0;
                        } else {
                            function11 = function1;
                        }
                        uhl uhlVarD17 = ut3.d0(yhzVar.j, wceVar2, 0);
                        strB = yhzVar.g;
                        if (strB == null) {
                            wceVar2.F0(-903493707);
                            strB = yhzVar.b(wceVar2);
                        } else {
                            wceVar2.F0(-903494637);
                        }
                        wceVar2.w(false);
                        String str18 = strB;
                        int i2111111 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
                        int i2111112 = ((i15 >> 9) & 14) | 1572864;
                        int i2111113 = i15 >> 6;
                        wceVar = wceVar2;
                        d(str18, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD17.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i2111111, i2111112 | (i2111113 & 896) | (i2111113 & 7168) | (57344 & i2111113) | (i2111113 & 458752), 2048);
                        o7lVar3 = o7lVar4;
                        f5 = f7;
                        f6 = f8;
                        function6 = function9;
                        function7 = function10;
                        function8 = function11;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        o7lVar3 = o7lVar2;
                        f5 = f3;
                        f6 = f4;
                        function6 = function4;
                        function7 = function5;
                        function8 = function1;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: thz
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                                return Unit.a;
                            }
                        };
                    }
                }
                i3 |= 24576;
                function4 = function2;
                i10 = i2 & 32;
                if (i10 != 0) {
                    if ((196608 & i) == 0) {
                        function5 = function0;
                        if (wceVar2.j(function5)) {
                            i11 = 131072;
                        } else {
                            i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i3 |= i11;
                    }
                    i12 = i2 & 64;
                    if (i12 != 0) {
                        i3 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        if (wceVar2.j(function1)) {
                            i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i13 = 524288;
                        }
                        i3 |= i13;
                    }
                    if ((i & 12582912) == 0) {
                        int i111114 = i3;
                        if (wceVar2.j(function3)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i14 = i111114 | i16;
                    } else {
                        i14 = i3;
                    }
                    if ((i14 & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar2.t0(i14 & 1, z)) {
                        if (i17 != 0) {
                            int i111115 = i14;
                            o7lVar4 = l7l.b;
                            i15 = i111115;
                        } else {
                            i15 = i14;
                            o7lVar4 = o7lVar2;
                        }
                        if (i4 != 0) {
                            f7 = 1.0f;
                        } else {
                            f7 = f3;
                        }
                        if (i6 != 0) {
                            f8 = 1.0f;
                        } else {
                            f8 = f4;
                        }
                        if (i8 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        pk5Var = qk5.a;
                        if (i10 != 0) {
                            objO1 = wceVar2.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new e3z((byte) 12);
                                wceVar2.R0(objO1);
                            }
                            function10 = (Function0) objO1;
                        } else {
                            function10 = function5;
                        }
                        if (i12 != 0) {
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new e3z(HttpConstants.CR);
                                wceVar2.R0(objO0);
                            }
                            function11 = (Function0) objO0;
                        } else {
                            function11 = function1;
                        }
                        uhl uhlVarD18 = ut3.d0(yhzVar.j, wceVar2, 0);
                        strB = yhzVar.g;
                        if (strB == null) {
                            wceVar2.F0(-903493707);
                            strB = yhzVar.b(wceVar2);
                        } else {
                            wceVar2.F0(-903494637);
                        }
                        wceVar2.w(false);
                        String str19 = strB;
                        int i2111114 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
                        int i2111115 = ((i15 >> 9) & 14) | 1572864;
                        int i2111116 = i15 >> 6;
                        wceVar = wceVar2;
                        d(str19, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD18.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i2111114, i2111115 | (i2111116 & 896) | (i2111116 & 7168) | (57344 & i2111116) | (i2111116 & 458752), 2048);
                        o7lVar3 = o7lVar4;
                        f5 = f7;
                        f6 = f8;
                        function6 = function9;
                        function7 = function10;
                        function8 = function11;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        o7lVar3 = o7lVar2;
                        f5 = f3;
                        f6 = f4;
                        function6 = function4;
                        function7 = function5;
                        function8 = function1;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: thz
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                                return Unit.a;
                            }
                        };
                    }
                }
                i3 |= 196608;
                function5 = function0;
                i12 = i2 & 64;
                if (i12 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (wceVar2.j(function1)) {
                        i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i13 = 524288;
                    }
                    i3 |= i13;
                }
                if ((i & 12582912) == 0) {
                    int i111116 = i3;
                    if (wceVar2.j(function3)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i14 = i111116 | i16;
                } else {
                    i14 = i3;
                }
                if ((i14 & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar2.t0(i14 & 1, z)) {
                    if (i17 != 0) {
                        int i111117 = i14;
                        o7lVar4 = l7l.b;
                        i15 = i111117;
                    } else {
                        i15 = i14;
                        o7lVar4 = o7lVar2;
                    }
                    if (i4 != 0) {
                        f7 = 1.0f;
                    } else {
                        f7 = f3;
                    }
                    if (i6 != 0) {
                        f8 = 1.0f;
                    } else {
                        f8 = f4;
                    }
                    if (i8 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    pk5Var = qk5.a;
                    if (i10 != 0) {
                        objO1 = wceVar2.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new e3z((byte) 12);
                            wceVar2.R0(objO1);
                        }
                        function10 = (Function0) objO1;
                    } else {
                        function10 = function5;
                    }
                    if (i12 != 0) {
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new e3z(HttpConstants.CR);
                            wceVar2.R0(objO0);
                        }
                        function11 = (Function0) objO0;
                    } else {
                        function11 = function1;
                    }
                    uhl uhlVarD19 = ut3.d0(yhzVar.j, wceVar2, 0);
                    strB = yhzVar.g;
                    if (strB == null) {
                        wceVar2.F0(-903493707);
                        strB = yhzVar.b(wceVar2);
                    } else {
                        wceVar2.F0(-903494637);
                    }
                    wceVar2.w(false);
                    String str110 = strB;
                    int i2111117 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
                    int i2111118 = ((i15 >> 9) & 14) | 1572864;
                    int i2111119 = i15 >> 6;
                    wceVar = wceVar2;
                    d(str110, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD19.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i2111117, i2111118 | (i2111119 & 896) | (i2111119 & 7168) | (57344 & i2111119) | (i2111119 & 458752), 2048);
                    o7lVar3 = o7lVar4;
                    f5 = f7;
                    f6 = f8;
                    function6 = function9;
                    function7 = function10;
                    function8 = function11;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    f5 = f3;
                    f6 = f4;
                    function6 = function4;
                    function7 = function5;
                    function8 = function1;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: thz
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 3072;
            f4 = f2;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    function4 = function2;
                    if (wceVar2.j(function4)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 32;
                if (i10 != 0) {
                    if ((196608 & i) == 0) {
                        function5 = function0;
                        if (wceVar2.j(function5)) {
                            i11 = 131072;
                        } else {
                            i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i3 |= i11;
                    }
                    i12 = i2 & 64;
                    if (i12 != 0) {
                        i3 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        if (wceVar2.j(function1)) {
                            i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i13 = 524288;
                        }
                        i3 |= i13;
                    }
                    if ((i & 12582912) == 0) {
                        int i111118 = i3;
                        if (wceVar2.j(function3)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i14 = i111118 | i16;
                    } else {
                        i14 = i3;
                    }
                    if ((i14 & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar2.t0(i14 & 1, z)) {
                        if (i17 != 0) {
                            int i111119 = i14;
                            o7lVar4 = l7l.b;
                            i15 = i111119;
                        } else {
                            i15 = i14;
                            o7lVar4 = o7lVar2;
                        }
                        if (i4 != 0) {
                            f7 = 1.0f;
                        } else {
                            f7 = f3;
                        }
                        if (i6 != 0) {
                            f8 = 1.0f;
                        } else {
                            f8 = f4;
                        }
                        if (i8 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        pk5Var = qk5.a;
                        if (i10 != 0) {
                            objO1 = wceVar2.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new e3z((byte) 12);
                                wceVar2.R0(objO1);
                            }
                            function10 = (Function0) objO1;
                        } else {
                            function10 = function5;
                        }
                        if (i12 != 0) {
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new e3z(HttpConstants.CR);
                                wceVar2.R0(objO0);
                            }
                            function11 = (Function0) objO0;
                        } else {
                            function11 = function1;
                        }
                        uhl uhlVarD110 = ut3.d0(yhzVar.j, wceVar2, 0);
                        strB = yhzVar.g;
                        if (strB == null) {
                            wceVar2.F0(-903493707);
                            strB = yhzVar.b(wceVar2);
                        } else {
                            wceVar2.F0(-903494637);
                        }
                        wceVar2.w(false);
                        String str111 = strB;
                        int i21111110 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
                        int i21111111 = ((i15 >> 9) & 14) | 1572864;
                        int i21111112 = i15 >> 6;
                        wceVar = wceVar2;
                        d(str111, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD110.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i21111110, i21111111 | (i21111112 & 896) | (i21111112 & 7168) | (57344 & i21111112) | (i21111112 & 458752), 2048);
                        o7lVar3 = o7lVar4;
                        f5 = f7;
                        f6 = f8;
                        function6 = function9;
                        function7 = function10;
                        function8 = function11;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        o7lVar3 = o7lVar2;
                        f5 = f3;
                        f6 = f4;
                        function6 = function4;
                        function7 = function5;
                        function8 = function1;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: thz
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                                return Unit.a;
                            }
                        };
                    }
                }
                i3 |= 196608;
                function5 = function0;
                i12 = i2 & 64;
                if (i12 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (wceVar2.j(function1)) {
                        i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i13 = 524288;
                    }
                    i3 |= i13;
                }
                if ((i & 12582912) == 0) {
                    int i1111110 = i3;
                    if (wceVar2.j(function3)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i14 = i1111110 | i16;
                } else {
                    i14 = i3;
                }
                if ((i14 & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar2.t0(i14 & 1, z)) {
                    if (i17 != 0) {
                        int i1111111 = i14;
                        o7lVar4 = l7l.b;
                        i15 = i1111111;
                    } else {
                        i15 = i14;
                        o7lVar4 = o7lVar2;
                    }
                    if (i4 != 0) {
                        f7 = 1.0f;
                    } else {
                        f7 = f3;
                    }
                    if (i6 != 0) {
                        f8 = 1.0f;
                    } else {
                        f8 = f4;
                    }
                    if (i8 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    pk5Var = qk5.a;
                    if (i10 != 0) {
                        objO1 = wceVar2.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new e3z((byte) 12);
                            wceVar2.R0(objO1);
                        }
                        function10 = (Function0) objO1;
                    } else {
                        function10 = function5;
                    }
                    if (i12 != 0) {
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new e3z(HttpConstants.CR);
                            wceVar2.R0(objO0);
                        }
                        function11 = (Function0) objO0;
                    } else {
                        function11 = function1;
                    }
                    uhl uhlVarD111 = ut3.d0(yhzVar.j, wceVar2, 0);
                    strB = yhzVar.g;
                    if (strB == null) {
                        wceVar2.F0(-903493707);
                        strB = yhzVar.b(wceVar2);
                    } else {
                        wceVar2.F0(-903494637);
                    }
                    wceVar2.w(false);
                    String str112 = strB;
                    int i21111113 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
                    int i21111114 = ((i15 >> 9) & 14) | 1572864;
                    int i21111115 = i15 >> 6;
                    wceVar = wceVar2;
                    d(str112, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD111.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i21111113, i21111114 | (i21111115 & 896) | (i21111115 & 7168) | (57344 & i21111115) | (i21111115 & 458752), 2048);
                    o7lVar3 = o7lVar4;
                    f5 = f7;
                    f6 = f8;
                    function6 = function9;
                    function7 = function10;
                    function8 = function11;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    f5 = f3;
                    f6 = f4;
                    function6 = function4;
                    function7 = function5;
                    function8 = function1;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: thz
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 24576;
            function4 = function2;
            i10 = i2 & 32;
            if (i10 != 0) {
                if ((196608 & i) == 0) {
                    function5 = function0;
                    if (wceVar2.j(function5)) {
                        i11 = 131072;
                    } else {
                        i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i3 |= i11;
                }
                i12 = i2 & 64;
                if (i12 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (wceVar2.j(function1)) {
                        i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i13 = 524288;
                    }
                    i3 |= i13;
                }
                if ((i & 12582912) == 0) {
                    int i1111112 = i3;
                    if (wceVar2.j(function3)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i14 = i1111112 | i16;
                } else {
                    i14 = i3;
                }
                if ((i14 & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar2.t0(i14 & 1, z)) {
                    if (i17 != 0) {
                        int i1111113 = i14;
                        o7lVar4 = l7l.b;
                        i15 = i1111113;
                    } else {
                        i15 = i14;
                        o7lVar4 = o7lVar2;
                    }
                    if (i4 != 0) {
                        f7 = 1.0f;
                    } else {
                        f7 = f3;
                    }
                    if (i6 != 0) {
                        f8 = 1.0f;
                    } else {
                        f8 = f4;
                    }
                    if (i8 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    pk5Var = qk5.a;
                    if (i10 != 0) {
                        objO1 = wceVar2.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new e3z((byte) 12);
                            wceVar2.R0(objO1);
                        }
                        function10 = (Function0) objO1;
                    } else {
                        function10 = function5;
                    }
                    if (i12 != 0) {
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new e3z(HttpConstants.CR);
                            wceVar2.R0(objO0);
                        }
                        function11 = (Function0) objO0;
                    } else {
                        function11 = function1;
                    }
                    uhl uhlVarD112 = ut3.d0(yhzVar.j, wceVar2, 0);
                    strB = yhzVar.g;
                    if (strB == null) {
                        wceVar2.F0(-903493707);
                        strB = yhzVar.b(wceVar2);
                    } else {
                        wceVar2.F0(-903494637);
                    }
                    wceVar2.w(false);
                    String str113 = strB;
                    int i21111116 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
                    int i21111117 = ((i15 >> 9) & 14) | 1572864;
                    int i21111118 = i15 >> 6;
                    wceVar = wceVar2;
                    d(str113, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD112.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i21111116, i21111117 | (i21111118 & 896) | (i21111118 & 7168) | (57344 & i21111118) | (i21111118 & 458752), 2048);
                    o7lVar3 = o7lVar4;
                    f5 = f7;
                    f6 = f8;
                    function6 = function9;
                    function7 = function10;
                    function8 = function11;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    f5 = f3;
                    f6 = f4;
                    function6 = function4;
                    function7 = function5;
                    function8 = function1;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: thz
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 196608;
            function5 = function0;
            i12 = i2 & 64;
            if (i12 != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (wceVar2.j(function1)) {
                    i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i13 = 524288;
                }
                i3 |= i13;
            }
            if ((i & 12582912) == 0) {
                int i1111114 = i3;
                if (wceVar2.j(function3)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i14 = i1111114 | i16;
            } else {
                i14 = i3;
            }
            if ((i14 & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i14 & 1, z)) {
                if (i17 != 0) {
                    int i1111115 = i14;
                    o7lVar4 = l7l.b;
                    i15 = i1111115;
                } else {
                    i15 = i14;
                    o7lVar4 = o7lVar2;
                }
                if (i4 != 0) {
                    f7 = 1.0f;
                } else {
                    f7 = f3;
                }
                if (i6 != 0) {
                    f8 = 1.0f;
                } else {
                    f8 = f4;
                }
                if (i8 != 0) {
                    function9 = null;
                } else {
                    function9 = function4;
                }
                pk5Var = qk5.a;
                if (i10 != 0) {
                    objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new e3z((byte) 12);
                        wceVar2.R0(objO1);
                    }
                    function10 = (Function0) objO1;
                } else {
                    function10 = function5;
                }
                if (i12 != 0) {
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new e3z(HttpConstants.CR);
                        wceVar2.R0(objO0);
                    }
                    function11 = (Function0) objO0;
                } else {
                    function11 = function1;
                }
                uhl uhlVarD113 = ut3.d0(yhzVar.j, wceVar2, 0);
                strB = yhzVar.g;
                if (strB == null) {
                    wceVar2.F0(-903493707);
                    strB = yhzVar.b(wceVar2);
                } else {
                    wceVar2.F0(-903494637);
                }
                wceVar2.w(false);
                String str114 = strB;
                int i21111119 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
                int i211111110 = ((i15 >> 9) & 14) | 1572864;
                int i211111111 = i15 >> 6;
                wceVar = wceVar2;
                d(str114, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD113.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i21111119, i211111110 | (i211111111 & 896) | (i211111111 & 7168) | (57344 & i211111111) | (i211111111 & 458752), 2048);
                o7lVar3 = o7lVar4;
                f5 = f7;
                f6 = f8;
                function6 = function9;
                function7 = function10;
                function8 = function11;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                o7lVar3 = o7lVar2;
                f5 = f3;
                f6 = f4;
                function6 = function4;
                function7 = function5;
                function8 = function1;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: thz
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 384;
        f3 = f;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                f4 = f2;
                if (wceVar2.e(f4)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    function4 = function2;
                    if (wceVar2.j(function4)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 32;
                if (i10 != 0) {
                    if ((196608 & i) == 0) {
                        function5 = function0;
                        if (wceVar2.j(function5)) {
                            i11 = 131072;
                        } else {
                            i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i3 |= i11;
                    }
                    i12 = i2 & 64;
                    if (i12 != 0) {
                        i3 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        if (wceVar2.j(function1)) {
                            i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i13 = 524288;
                        }
                        i3 |= i13;
                    }
                    if ((i & 12582912) == 0) {
                        int i1111116 = i3;
                        if (wceVar2.j(function3)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i14 = i1111116 | i16;
                    } else {
                        i14 = i3;
                    }
                    if ((i14 & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar2.t0(i14 & 1, z)) {
                        if (i17 != 0) {
                            int i1111117 = i14;
                            o7lVar4 = l7l.b;
                            i15 = i1111117;
                        } else {
                            i15 = i14;
                            o7lVar4 = o7lVar2;
                        }
                        if (i4 != 0) {
                            f7 = 1.0f;
                        } else {
                            f7 = f3;
                        }
                        if (i6 != 0) {
                            f8 = 1.0f;
                        } else {
                            f8 = f4;
                        }
                        if (i8 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        pk5Var = qk5.a;
                        if (i10 != 0) {
                            objO1 = wceVar2.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new e3z((byte) 12);
                                wceVar2.R0(objO1);
                            }
                            function10 = (Function0) objO1;
                        } else {
                            function10 = function5;
                        }
                        if (i12 != 0) {
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new e3z(HttpConstants.CR);
                                wceVar2.R0(objO0);
                            }
                            function11 = (Function0) objO0;
                        } else {
                            function11 = function1;
                        }
                        uhl uhlVarD114 = ut3.d0(yhzVar.j, wceVar2, 0);
                        strB = yhzVar.g;
                        if (strB == null) {
                            wceVar2.F0(-903493707);
                            strB = yhzVar.b(wceVar2);
                        } else {
                            wceVar2.F0(-903494637);
                        }
                        wceVar2.w(false);
                        String str115 = strB;
                        int i211111112 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
                        int i211111113 = ((i15 >> 9) & 14) | 1572864;
                        int i211111114 = i15 >> 6;
                        wceVar = wceVar2;
                        d(str115, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD114.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i211111112, i211111113 | (i211111114 & 896) | (i211111114 & 7168) | (57344 & i211111114) | (i211111114 & 458752), 2048);
                        o7lVar3 = o7lVar4;
                        f5 = f7;
                        f6 = f8;
                        function6 = function9;
                        function7 = function10;
                        function8 = function11;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        o7lVar3 = o7lVar2;
                        f5 = f3;
                        f6 = f4;
                        function6 = function4;
                        function7 = function5;
                        function8 = function1;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: thz
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                                return Unit.a;
                            }
                        };
                    }
                }
                i3 |= 196608;
                function5 = function0;
                i12 = i2 & 64;
                if (i12 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (wceVar2.j(function1)) {
                        i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i13 = 524288;
                    }
                    i3 |= i13;
                }
                if ((i & 12582912) == 0) {
                    int i1111118 = i3;
                    if (wceVar2.j(function3)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i14 = i1111118 | i16;
                } else {
                    i14 = i3;
                }
                if ((i14 & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar2.t0(i14 & 1, z)) {
                    if (i17 != 0) {
                        int i1111119 = i14;
                        o7lVar4 = l7l.b;
                        i15 = i1111119;
                    } else {
                        i15 = i14;
                        o7lVar4 = o7lVar2;
                    }
                    if (i4 != 0) {
                        f7 = 1.0f;
                    } else {
                        f7 = f3;
                    }
                    if (i6 != 0) {
                        f8 = 1.0f;
                    } else {
                        f8 = f4;
                    }
                    if (i8 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    pk5Var = qk5.a;
                    if (i10 != 0) {
                        objO1 = wceVar2.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new e3z((byte) 12);
                            wceVar2.R0(objO1);
                        }
                        function10 = (Function0) objO1;
                    } else {
                        function10 = function5;
                    }
                    if (i12 != 0) {
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new e3z(HttpConstants.CR);
                            wceVar2.R0(objO0);
                        }
                        function11 = (Function0) objO0;
                    } else {
                        function11 = function1;
                    }
                    uhl uhlVarD115 = ut3.d0(yhzVar.j, wceVar2, 0);
                    strB = yhzVar.g;
                    if (strB == null) {
                        wceVar2.F0(-903493707);
                        strB = yhzVar.b(wceVar2);
                    } else {
                        wceVar2.F0(-903494637);
                    }
                    wceVar2.w(false);
                    String str116 = strB;
                    int i211111115 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
                    int i211111116 = ((i15 >> 9) & 14) | 1572864;
                    int i211111117 = i15 >> 6;
                    wceVar = wceVar2;
                    d(str116, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD115.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i211111115, i211111116 | (i211111117 & 896) | (i211111117 & 7168) | (57344 & i211111117) | (i211111117 & 458752), 2048);
                    o7lVar3 = o7lVar4;
                    f5 = f7;
                    f6 = f8;
                    function6 = function9;
                    function7 = function10;
                    function8 = function11;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    f5 = f3;
                    f6 = f4;
                    function6 = function4;
                    function7 = function5;
                    function8 = function1;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: thz
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 24576;
            function4 = function2;
            i10 = i2 & 32;
            if (i10 != 0) {
                if ((196608 & i) == 0) {
                    function5 = function0;
                    if (wceVar2.j(function5)) {
                        i11 = 131072;
                    } else {
                        i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i3 |= i11;
                }
                i12 = i2 & 64;
                if (i12 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (wceVar2.j(function1)) {
                        i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i13 = 524288;
                    }
                    i3 |= i13;
                }
                if ((i & 12582912) == 0) {
                    int i11111110 = i3;
                    if (wceVar2.j(function3)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i14 = i11111110 | i16;
                } else {
                    i14 = i3;
                }
                if ((i14 & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar2.t0(i14 & 1, z)) {
                    if (i17 != 0) {
                        int i11111111 = i14;
                        o7lVar4 = l7l.b;
                        i15 = i11111111;
                    } else {
                        i15 = i14;
                        o7lVar4 = o7lVar2;
                    }
                    if (i4 != 0) {
                        f7 = 1.0f;
                    } else {
                        f7 = f3;
                    }
                    if (i6 != 0) {
                        f8 = 1.0f;
                    } else {
                        f8 = f4;
                    }
                    if (i8 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    pk5Var = qk5.a;
                    if (i10 != 0) {
                        objO1 = wceVar2.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new e3z((byte) 12);
                            wceVar2.R0(objO1);
                        }
                        function10 = (Function0) objO1;
                    } else {
                        function10 = function5;
                    }
                    if (i12 != 0) {
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new e3z(HttpConstants.CR);
                            wceVar2.R0(objO0);
                        }
                        function11 = (Function0) objO0;
                    } else {
                        function11 = function1;
                    }
                    uhl uhlVarD116 = ut3.d0(yhzVar.j, wceVar2, 0);
                    strB = yhzVar.g;
                    if (strB == null) {
                        wceVar2.F0(-903493707);
                        strB = yhzVar.b(wceVar2);
                    } else {
                        wceVar2.F0(-903494637);
                    }
                    wceVar2.w(false);
                    String str117 = strB;
                    int i211111118 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
                    int i211111119 = ((i15 >> 9) & 14) | 1572864;
                    int i2111111110 = i15 >> 6;
                    wceVar = wceVar2;
                    d(str117, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD116.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i211111118, i211111119 | (i2111111110 & 896) | (i2111111110 & 7168) | (57344 & i2111111110) | (i2111111110 & 458752), 2048);
                    o7lVar3 = o7lVar4;
                    f5 = f7;
                    f6 = f8;
                    function6 = function9;
                    function7 = function10;
                    function8 = function11;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    f5 = f3;
                    f6 = f4;
                    function6 = function4;
                    function7 = function5;
                    function8 = function1;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: thz
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 196608;
            function5 = function0;
            i12 = i2 & 64;
            if (i12 != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (wceVar2.j(function1)) {
                    i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i13 = 524288;
                }
                i3 |= i13;
            }
            if ((i & 12582912) == 0) {
                int i11111112 = i3;
                if (wceVar2.j(function3)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i14 = i11111112 | i16;
            } else {
                i14 = i3;
            }
            if ((i14 & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i14 & 1, z)) {
                if (i17 != 0) {
                    int i11111113 = i14;
                    o7lVar4 = l7l.b;
                    i15 = i11111113;
                } else {
                    i15 = i14;
                    o7lVar4 = o7lVar2;
                }
                if (i4 != 0) {
                    f7 = 1.0f;
                } else {
                    f7 = f3;
                }
                if (i6 != 0) {
                    f8 = 1.0f;
                } else {
                    f8 = f4;
                }
                if (i8 != 0) {
                    function9 = null;
                } else {
                    function9 = function4;
                }
                pk5Var = qk5.a;
                if (i10 != 0) {
                    objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new e3z((byte) 12);
                        wceVar2.R0(objO1);
                    }
                    function10 = (Function0) objO1;
                } else {
                    function10 = function5;
                }
                if (i12 != 0) {
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new e3z(HttpConstants.CR);
                        wceVar2.R0(objO0);
                    }
                    function11 = (Function0) objO0;
                } else {
                    function11 = function1;
                }
                uhl uhlVarD117 = ut3.d0(yhzVar.j, wceVar2, 0);
                strB = yhzVar.g;
                if (strB == null) {
                    wceVar2.F0(-903493707);
                    strB = yhzVar.b(wceVar2);
                } else {
                    wceVar2.F0(-903494637);
                }
                wceVar2.w(false);
                String str118 = strB;
                int i2111111111 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
                int i2111111112 = ((i15 >> 9) & 14) | 1572864;
                int i2111111113 = i15 >> 6;
                wceVar = wceVar2;
                d(str118, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD117.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i2111111111, i2111111112 | (i2111111113 & 896) | (i2111111113 & 7168) | (57344 & i2111111113) | (i2111111113 & 458752), 2048);
                o7lVar3 = o7lVar4;
                f5 = f7;
                f6 = f8;
                function6 = function9;
                function7 = function10;
                function8 = function11;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                o7lVar3 = o7lVar2;
                f5 = f3;
                f6 = f4;
                function6 = function4;
                function7 = function5;
                function8 = function1;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: thz
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 3072;
        f4 = f2;
        i8 = i2 & 16;
        if (i8 != 0) {
            if ((i & 24576) == 0) {
                function4 = function2;
                if (wceVar2.j(function4)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            }
            i10 = i2 & 32;
            if (i10 != 0) {
                if ((196608 & i) == 0) {
                    function5 = function0;
                    if (wceVar2.j(function5)) {
                        i11 = 131072;
                    } else {
                        i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i3 |= i11;
                }
                i12 = i2 & 64;
                if (i12 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (wceVar2.j(function1)) {
                        i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i13 = 524288;
                    }
                    i3 |= i13;
                }
                if ((i & 12582912) == 0) {
                    int i11111114 = i3;
                    if (wceVar2.j(function3)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i14 = i11111114 | i16;
                } else {
                    i14 = i3;
                }
                if ((i14 & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar2.t0(i14 & 1, z)) {
                    if (i17 != 0) {
                        int i11111115 = i14;
                        o7lVar4 = l7l.b;
                        i15 = i11111115;
                    } else {
                        i15 = i14;
                        o7lVar4 = o7lVar2;
                    }
                    if (i4 != 0) {
                        f7 = 1.0f;
                    } else {
                        f7 = f3;
                    }
                    if (i6 != 0) {
                        f8 = 1.0f;
                    } else {
                        f8 = f4;
                    }
                    if (i8 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    pk5Var = qk5.a;
                    if (i10 != 0) {
                        objO1 = wceVar2.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new e3z((byte) 12);
                            wceVar2.R0(objO1);
                        }
                        function10 = (Function0) objO1;
                    } else {
                        function10 = function5;
                    }
                    if (i12 != 0) {
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new e3z(HttpConstants.CR);
                            wceVar2.R0(objO0);
                        }
                        function11 = (Function0) objO0;
                    } else {
                        function11 = function1;
                    }
                    uhl uhlVarD118 = ut3.d0(yhzVar.j, wceVar2, 0);
                    strB = yhzVar.g;
                    if (strB == null) {
                        wceVar2.F0(-903493707);
                        strB = yhzVar.b(wceVar2);
                    } else {
                        wceVar2.F0(-903494637);
                    }
                    wceVar2.w(false);
                    String str119 = strB;
                    int i2111111114 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
                    int i2111111115 = ((i15 >> 9) & 14) | 1572864;
                    int i2111111116 = i15 >> 6;
                    wceVar = wceVar2;
                    d(str119, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD118.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i2111111114, i2111111115 | (i2111111116 & 896) | (i2111111116 & 7168) | (57344 & i2111111116) | (i2111111116 & 458752), 2048);
                    o7lVar3 = o7lVar4;
                    f5 = f7;
                    f6 = f8;
                    function6 = function9;
                    function7 = function10;
                    function8 = function11;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    f5 = f3;
                    f6 = f4;
                    function6 = function4;
                    function7 = function5;
                    function8 = function1;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: thz
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 196608;
            function5 = function0;
            i12 = i2 & 64;
            if (i12 != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (wceVar2.j(function1)) {
                    i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i13 = 524288;
                }
                i3 |= i13;
            }
            if ((i & 12582912) == 0) {
                int i11111116 = i3;
                if (wceVar2.j(function3)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i14 = i11111116 | i16;
            } else {
                i14 = i3;
            }
            if ((i14 & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i14 & 1, z)) {
                if (i17 != 0) {
                    int i11111117 = i14;
                    o7lVar4 = l7l.b;
                    i15 = i11111117;
                } else {
                    i15 = i14;
                    o7lVar4 = o7lVar2;
                }
                if (i4 != 0) {
                    f7 = 1.0f;
                } else {
                    f7 = f3;
                }
                if (i6 != 0) {
                    f8 = 1.0f;
                } else {
                    f8 = f4;
                }
                if (i8 != 0) {
                    function9 = null;
                } else {
                    function9 = function4;
                }
                pk5Var = qk5.a;
                if (i10 != 0) {
                    objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new e3z((byte) 12);
                        wceVar2.R0(objO1);
                    }
                    function10 = (Function0) objO1;
                } else {
                    function10 = function5;
                }
                if (i12 != 0) {
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new e3z(HttpConstants.CR);
                        wceVar2.R0(objO0);
                    }
                    function11 = (Function0) objO0;
                } else {
                    function11 = function1;
                }
                uhl uhlVarD119 = ut3.d0(yhzVar.j, wceVar2, 0);
                strB = yhzVar.g;
                if (strB == null) {
                    wceVar2.F0(-903493707);
                    strB = yhzVar.b(wceVar2);
                } else {
                    wceVar2.F0(-903494637);
                }
                wceVar2.w(false);
                String str1110 = strB;
                int i2111111117 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
                int i2111111118 = ((i15 >> 9) & 14) | 1572864;
                int i2111111119 = i15 >> 6;
                wceVar = wceVar2;
                d(str1110, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD119.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i2111111117, i2111111118 | (i2111111119 & 896) | (i2111111119 & 7168) | (57344 & i2111111119) | (i2111111119 & 458752), 2048);
                o7lVar3 = o7lVar4;
                f5 = f7;
                f6 = f8;
                function6 = function9;
                function7 = function10;
                function8 = function11;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                o7lVar3 = o7lVar2;
                f5 = f3;
                f6 = f4;
                function6 = function4;
                function7 = function5;
                function8 = function1;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: thz
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 24576;
        function4 = function2;
        i10 = i2 & 32;
        if (i10 != 0) {
            if ((196608 & i) == 0) {
                function5 = function0;
                if (wceVar2.j(function5)) {
                    i11 = 131072;
                } else {
                    i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i3 |= i11;
            }
            i12 = i2 & 64;
            if (i12 != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (wceVar2.j(function1)) {
                    i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i13 = 524288;
                }
                i3 |= i13;
            }
            if ((i & 12582912) == 0) {
                int i11111118 = i3;
                if (wceVar2.j(function3)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i14 = i11111118 | i16;
            } else {
                i14 = i3;
            }
            if ((i14 & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i14 & 1, z)) {
                if (i17 != 0) {
                    int i11111119 = i14;
                    o7lVar4 = l7l.b;
                    i15 = i11111119;
                } else {
                    i15 = i14;
                    o7lVar4 = o7lVar2;
                }
                if (i4 != 0) {
                    f7 = 1.0f;
                } else {
                    f7 = f3;
                }
                if (i6 != 0) {
                    f8 = 1.0f;
                } else {
                    f8 = f4;
                }
                if (i8 != 0) {
                    function9 = null;
                } else {
                    function9 = function4;
                }
                pk5Var = qk5.a;
                if (i10 != 0) {
                    objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new e3z((byte) 12);
                        wceVar2.R0(objO1);
                    }
                    function10 = (Function0) objO1;
                } else {
                    function10 = function5;
                }
                if (i12 != 0) {
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new e3z(HttpConstants.CR);
                        wceVar2.R0(objO0);
                    }
                    function11 = (Function0) objO0;
                } else {
                    function11 = function1;
                }
                uhl uhlVarD1110 = ut3.d0(yhzVar.j, wceVar2, 0);
                strB = yhzVar.g;
                if (strB == null) {
                    wceVar2.F0(-903493707);
                    strB = yhzVar.b(wceVar2);
                } else {
                    wceVar2.F0(-903494637);
                }
                wceVar2.w(false);
                String str1111 = strB;
                int i21111111110 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
                int i21111111111 = ((i15 >> 9) & 14) | 1572864;
                int i21111111112 = i15 >> 6;
                wceVar = wceVar2;
                d(str1111, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD1110.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i21111111110, i21111111111 | (i21111111112 & 896) | (i21111111112 & 7168) | (57344 & i21111111112) | (i21111111112 & 458752), 2048);
                o7lVar3 = o7lVar4;
                f5 = f7;
                f6 = f8;
                function6 = function9;
                function7 = function10;
                function8 = function11;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                o7lVar3 = o7lVar2;
                f5 = f3;
                f6 = f4;
                function6 = function4;
                function7 = function5;
                function8 = function1;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: thz
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 196608;
        function5 = function0;
        i12 = i2 & 64;
        if (i12 != 0) {
            i3 |= 1572864;
        } else if ((i & 1572864) == 0) {
            if (wceVar2.j(function1)) {
                i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
            } else {
                i13 = 524288;
            }
            i3 |= i13;
        }
        if ((i & 12582912) == 0) {
            int i111111110 = i3;
            if (wceVar2.j(function3)) {
                i16 = 8388608;
            } else {
                i16 = 4194304;
            }
            i14 = i111111110 | i16;
        } else {
            i14 = i3;
        }
        if ((i14 & 4793491) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar2.t0(i14 & 1, z)) {
            if (i17 != 0) {
                int i111111111 = i14;
                o7lVar4 = l7l.b;
                i15 = i111111111;
            } else {
                i15 = i14;
                o7lVar4 = o7lVar2;
            }
            if (i4 != 0) {
                f7 = 1.0f;
            } else {
                f7 = f3;
            }
            if (i6 != 0) {
                f8 = 1.0f;
            } else {
                f8 = f4;
            }
            if (i8 != 0) {
                function9 = null;
            } else {
                function9 = function4;
            }
            pk5Var = qk5.a;
            if (i10 != 0) {
                objO1 = wceVar2.o0();
                if (objO1 == pk5Var) {
                    objO1 = new e3z((byte) 12);
                    wceVar2.R0(objO1);
                }
                function10 = (Function0) objO1;
            } else {
                function10 = function5;
            }
            if (i12 != 0) {
                objO0 = wceVar2.o0();
                if (objO0 == pk5Var) {
                    objO0 = new e3z(HttpConstants.CR);
                    wceVar2.R0(objO0);
                }
                function11 = (Function0) objO0;
            } else {
                function11 = function1;
            }
            uhl uhlVarD1111 = ut3.d0(yhzVar.j, wceVar2, 0);
            strB = yhzVar.g;
            if (strB == null) {
                wceVar2.F0(-903493707);
                strB = yhzVar.b(wceVar2);
            } else {
                wceVar2.F0(-903494637);
            }
            wceVar2.w(false);
            String str1112 = strB;
            int i21111111113 = ((i15 << 18) & 29360128) | ((i15 << 21) & 1879048192);
            int i21111111114 = ((i15 >> 9) & 14) | 1572864;
            int i21111111115 = i15 >> 6;
            wceVar = wceVar2;
            d(str1112, dpy.f(yhzVar.c), new bpy(R.string.default_trail_image_content_description), yhzVar.h, yhzVar.k, yhzVar.l, (pm9) uhlVarD1111.getValue(), o7lVar4, yhzVar.o, f7, f8, null, function9, function10, function11, function3, szr.K(-971969215, wceVar2, new x4u(yhzVar, (byte) 16)), wceVar, i21111111113, i21111111114 | (i21111111115 & 896) | (i21111111115 & 7168) | (57344 & i21111111115) | (i21111111115 & 458752), 2048);
            o7lVar3 = o7lVar4;
            f5 = f7;
            f6 = f8;
            function6 = function9;
            function7 = function10;
            function8 = function11;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar3 = o7lVar2;
            f5 = f3;
            f6 = f4;
            function6 = function4;
            function7 = function5;
            function8 = function1;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: thz
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    waj.D(yhzVar, o7lVar3, f5, f6, function6, function7, function8, function3, (rk5) obj, p45.i0(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }

    public static final void E(int i, rk5 rk5Var, o7l o7lVar, Function0 function0, boolean z) {
        int i2;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-550614140);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.i(z) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            vlf vlfVar = vlf.j;
            l7l l7lVar = l7l.b;
            o7l o7lVarT = e78.T(l7lVar, "TrailCardListItem.SaveToListButton");
            mx8 mx8Var = mx8.a;
            fx8 fx8Var = fx8.i;
            a8g a8gVar = a8g.SMALL;
            mx8 mx8Var2 = zfx.a;
            vlfVar.o(true, fx8Var, "", null, l29.d, py8.d, a8gVar, z ? a9g.b : c9g.b, x7g.b, o7lVarT, function0, wceVar, 907545990, i3 & SyslogConstants.LOG_ALERT);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xx2(z, function0, o7lVar2, i, (byte) 6);
        }
    }

    public static final void F(List list, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(923107201);
        int i2 = (wceVar.h(list) ? 4 : 2) | i;
        byte b2 = 10;
        if (!wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            wceVar.w0();
        } else if (list.isEmpty()) {
            wceVar.F0(-388690559);
            wceVar.w(false);
        } else {
            wceVar.F0(-388876993);
            wceVar.F0(-1952206083);
            List list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((cpy) it.next()).c(wceVar, 0));
            }
            wceVar.w(false);
            G(new apy(CollectionsKt.b0(arrayList, " · ", null, null, null, 62)), wceVar, 0);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d01(list, i, b2);
        }
    }

    public static final void G(cpy cpyVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-505732954);
        int i2 = (wceVar.h(cpyVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            vlf vlfVar = vlf.u;
            uiy uiyVar = uiy.Size100;
            mx8 mx8Var = zfx.a;
            vlfVar.I(cpyVar, null, null, o29.d, uiyVar, 2, 1, null, Boolean.TRUE, null, wceVar, (i2 & 14) | 102457344, 0, 646);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yyc(cpyVar, i, (byte) 8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0195  */
    /* JADX WARN: Code duplicated, block: B:103:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:104:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:106:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:108:0x01db  */
    /* JADX WARN: Code duplicated, block: B:111:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:113:0x020e  */
    /* JADX WARN: Code duplicated, block: B:117:0x0225  */
    /* JADX WARN: Code duplicated, block: B:120:0x0233  */
    /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:81:0x00db  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:90:0x012e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0132  */
    /* JADX WARN: Code duplicated, block: B:94:0x0156 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:97:0x0167  */
    /* JADX WARN: Code duplicated, block: B:99:0x0191  */
    public static final void H(boolean z, final boolean z2, final boolean z3, pm9 pm9Var, Function0 function0, final Function0 function1, o7l o7lVar, float f, Function2 function2, rk5 rk5Var, final int i, final int i2) {
        int i3;
        float f2;
        int i4;
        Function2 function3;
        int i5;
        Function2 function4;
        boolean z4;
        boolean z5;
        final float f3;
        final o7l o7lVar2;
        Function2 function5;
        final Function2 function6;
        f6s f6sVarE;
        boolean z6;
        l7l l7lVar;
        int i6;
        vuh vuhVar;
        wa1 wa1Var;
        wa1 wa1Var2;
        wa1 wa1Var3;
        qa0 qa0Var;
        boolean z7;
        wa1 wa1Var4;
        int i7;
        boolean z8;
        boolean z9;
        final pm9 pm9Var2 = pm9Var;
        final Function0 function7 = function0;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1301652660);
        if ((i & 6) == 0) {
            i3 = (wceVar.i(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.i(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.i(z3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar.h(pm9Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= wceVar.j(function7) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= wceVar.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i8 = 1572864 | i3;
        int i9 = i2 & 128;
        if (i9 == 0) {
            if ((12582912 & i) == 0) {
                f2 = f;
                i8 |= wceVar.e(f2) ? 8388608 : 4194304;
            }
            i4 = i2 & 256;
            if (i4 != 0) {
                if ((100663296 & i) == 0) {
                    function3 = function2;
                    if (wceVar.j(function3)) {
                        i5 = 67108864;
                    } else {
                        i5 = 33554432;
                    }
                    i8 |= i5;
                    function4 = function3;
                }
                if ((38347923 & i8) != 38347922) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (wceVar.t0(i8 & 1, z4)) {
                    if (i9 != 0) {
                        f2 = 1.0f;
                    }
                    if (i4 != 0) {
                        function4 = null;
                    }
                    if (z3 || f2 <= 0.0f) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    l7lVar = l7l.b;
                    if (z3 && !z2 && function4 == null) {
                        wceVar.F0(1726927574);
                        wceVar.w(false);
                        z5 = z;
                    } else {
                        wceVar.F0(1725857981);
                        zfx.b.getClass();
                        e78.d(wceVar, phw.r(l7lVar, y29.C));
                        idu iduVarA = hdu.a(al6.c, jy9.m, wceVar, 54);
                        i6 = i8;
                        int iHashCode = Long.hashCode(wceVar.T);
                        q2q q2qVarP = wceVar.p();
                        o7l o7lVarF = e78.F(wceVar, l7lVar);
                        jk5.j0.getClass();
                        vuhVar = ik5.b;
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        wa1Var = ik5.g;
                        h7z.f(wceVar, iduVarA, wa1Var);
                        wa1Var2 = ik5.f;
                        h7z.f(wceVar, q2qVarP, wa1Var2);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        wa1Var3 = ik5.j;
                        h7z.b(wceVar, numValueOf, wa1Var3);
                        qa0Var = ik5.k;
                        h7z.e(wceVar, qa0Var);
                        z7 = z6;
                        wa1Var4 = ik5.d;
                        h7z.f(wceVar, o7lVarF, wa1Var4);
                        if (z3 && function4 == null) {
                            wceVar.F0(690595607);
                            wceVar.w(false);
                            i7 = i6;
                        } else {
                            wceVar.F0(690010358);
                            o7l o7lVarN = phw.n(l7lVar, y29.G);
                            i7 = i6;
                            mok mokVarC = rj3.c(jy9.g, false);
                            int iHashCode2 = Long.hashCode(wceVar.T);
                            q2q q2qVarP2 = wceVar.p();
                            o7l o7lVarF2 = e78.F(wceVar, o7lVarN);
                            wceVar.J0();
                            if (wceVar.S) {
                                wceVar.o(vuhVar);
                            } else {
                                wceVar.U0();
                            }
                            h7z.f(wceVar, mokVarC, wa1Var);
                            h7z.f(wceVar, q2qVarP2, wa1Var2);
                            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
                            h7z.f(wceVar, o7lVarF2, wa1Var4);
                            if (z7) {
                                wceVar.F0(-534989224);
                                pm9Var2 = pm9Var;
                                function7 = function0;
                                z(pm9Var2, function7, a930.k(l7lVar, f2), wceVar, (i7 >> 9) & 126);
                                z8 = false;
                                wceVar.w(false);
                            } else {
                                pm9Var2 = pm9Var;
                                function7 = function0;
                                z8 = false;
                                wceVar.F0(-534683626);
                                wceVar.w(false);
                            }
                            if (function4 == null) {
                                wceVar.F0(-534645683);
                            } else {
                                wceVar.F0(-1125625292);
                                function4.invoke(wceVar, Integer.valueOf((i7 >> 24) & 14));
                            }
                            wceVar.w(z8);
                            wceVar.w(true);
                            wceVar.w(z8);
                        }
                        if (z2) {
                            wceVar.F0(690632218);
                            z5 = z;
                            E((i7 & 14) | ((i7 >> 12) & SyslogConstants.LOG_ALERT), wceVar, null, function1, z5);
                            z9 = false;
                            wceVar.w(false);
                        } else {
                            z9 = false;
                            z5 = z;
                            wceVar.F0(690783095);
                            wceVar.w(false);
                        }
                        wceVar.w(true);
                        wceVar.w(z9);
                    }
                    f3 = f2;
                    o7lVar2 = l7lVar;
                    function5 = function4;
                } else {
                    z5 = z;
                    wceVar.w0();
                    f3 = f2;
                    o7lVar2 = o7lVar;
                    function5 = function4;
                }
                function6 = function5;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    final boolean z10 = z5;
                    f6sVarE.d = new Function2() { // from class: whz
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            waj.H(z10, z2, z3, pm9Var2, function7, function1, o7lVar2, f3, function6, (rk5) obj, p45.i0(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i8 |= 100663296;
            function4 = function2;
            if ((38347923 & i8) != 38347922) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (wceVar.t0(i8 & 1, z4)) {
                if (i9 != 0) {
                    f2 = 1.0f;
                }
                if (i4 != 0) {
                    function4 = null;
                }
                if (z3) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                l7lVar = l7l.b;
                if (z3) {
                    wceVar.F0(1725857981);
                    zfx.b.getClass();
                    e78.d(wceVar, phw.r(l7lVar, y29.C));
                    idu iduVarA2 = hdu.a(al6.c, jy9.m, wceVar, 54);
                    i6 = i8;
                    int iHashCode3 = Long.hashCode(wceVar.T);
                    q2q q2qVarP3 = wceVar.p();
                    o7l o7lVarF3 = e78.F(wceVar, l7lVar);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    wa1Var = ik5.g;
                    h7z.f(wceVar, iduVarA2, wa1Var);
                    wa1Var2 = ik5.f;
                    h7z.f(wceVar, q2qVarP3, wa1Var2);
                    Integer numValueOf2 = Integer.valueOf(iHashCode3);
                    wa1Var3 = ik5.j;
                    h7z.b(wceVar, numValueOf2, wa1Var3);
                    qa0Var = ik5.k;
                    h7z.e(wceVar, qa0Var);
                    z7 = z6;
                    wa1Var4 = ik5.d;
                    h7z.f(wceVar, o7lVarF3, wa1Var4);
                    if (z3) {
                        wceVar.F0(690010358);
                        o7l o7lVarN2 = phw.n(l7lVar, y29.G);
                        i7 = i6;
                        mok mokVarC2 = rj3.c(jy9.g, false);
                        int iHashCode4 = Long.hashCode(wceVar.T);
                        q2q q2qVarP4 = wceVar.p();
                        o7l o7lVarF4 = e78.F(wceVar, o7lVarN2);
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, mokVarC2, wa1Var);
                        h7z.f(wceVar, q2qVarP4, wa1Var2);
                        u.A(iHashCode4, wceVar, wa1Var3, wceVar, qa0Var);
                        h7z.f(wceVar, o7lVarF4, wa1Var4);
                        if (z7) {
                            wceVar.F0(-534989224);
                            pm9Var2 = pm9Var;
                            function7 = function0;
                            z(pm9Var2, function7, a930.k(l7lVar, f2), wceVar, (i7 >> 9) & 126);
                            z8 = false;
                            wceVar.w(false);
                        } else {
                            pm9Var2 = pm9Var;
                            function7 = function0;
                            z8 = false;
                            wceVar.F0(-534683626);
                            wceVar.w(false);
                        }
                        if (function4 == null) {
                            wceVar.F0(-534645683);
                        } else {
                            wceVar.F0(-1125625292);
                            function4.invoke(wceVar, Integer.valueOf((i7 >> 24) & 14));
                        }
                        wceVar.w(z8);
                        wceVar.w(true);
                        wceVar.w(z8);
                    } else {
                        wceVar.F0(690010358);
                        o7l o7lVarN3 = phw.n(l7lVar, y29.G);
                        i7 = i6;
                        mok mokVarC3 = rj3.c(jy9.g, false);
                        int iHashCode5 = Long.hashCode(wceVar.T);
                        q2q q2qVarP5 = wceVar.p();
                        o7l o7lVarF5 = e78.F(wceVar, o7lVarN3);
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, mokVarC3, wa1Var);
                        h7z.f(wceVar, q2qVarP5, wa1Var2);
                        u.A(iHashCode5, wceVar, wa1Var3, wceVar, qa0Var);
                        h7z.f(wceVar, o7lVarF5, wa1Var4);
                        if (z7) {
                            wceVar.F0(-534989224);
                            pm9Var2 = pm9Var;
                            function7 = function0;
                            z(pm9Var2, function7, a930.k(l7lVar, f2), wceVar, (i7 >> 9) & 126);
                            z8 = false;
                            wceVar.w(false);
                        } else {
                            pm9Var2 = pm9Var;
                            function7 = function0;
                            z8 = false;
                            wceVar.F0(-534683626);
                            wceVar.w(false);
                        }
                        if (function4 == null) {
                            wceVar.F0(-534645683);
                        } else {
                            wceVar.F0(-1125625292);
                            function4.invoke(wceVar, Integer.valueOf((i7 >> 24) & 14));
                        }
                        wceVar.w(z8);
                        wceVar.w(true);
                        wceVar.w(z8);
                    }
                    if (z2) {
                        wceVar.F0(690632218);
                        z5 = z;
                        E((i7 & 14) | ((i7 >> 12) & SyslogConstants.LOG_ALERT), wceVar, null, function1, z5);
                        z9 = false;
                        wceVar.w(false);
                    } else {
                        z9 = false;
                        z5 = z;
                        wceVar.F0(690783095);
                        wceVar.w(false);
                    }
                    wceVar.w(true);
                    wceVar.w(z9);
                } else {
                    wceVar.F0(1725857981);
                    zfx.b.getClass();
                    e78.d(wceVar, phw.r(l7lVar, y29.C));
                    idu iduVarA3 = hdu.a(al6.c, jy9.m, wceVar, 54);
                    i6 = i8;
                    int iHashCode6 = Long.hashCode(wceVar.T);
                    q2q q2qVarP6 = wceVar.p();
                    o7l o7lVarF6 = e78.F(wceVar, l7lVar);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    wa1Var = ik5.g;
                    h7z.f(wceVar, iduVarA3, wa1Var);
                    wa1Var2 = ik5.f;
                    h7z.f(wceVar, q2qVarP6, wa1Var2);
                    Integer numValueOf3 = Integer.valueOf(iHashCode6);
                    wa1Var3 = ik5.j;
                    h7z.b(wceVar, numValueOf3, wa1Var3);
                    qa0Var = ik5.k;
                    h7z.e(wceVar, qa0Var);
                    z7 = z6;
                    wa1Var4 = ik5.d;
                    h7z.f(wceVar, o7lVarF6, wa1Var4);
                    if (z3) {
                        wceVar.F0(690010358);
                        o7l o7lVarN4 = phw.n(l7lVar, y29.G);
                        i7 = i6;
                        mok mokVarC4 = rj3.c(jy9.g, false);
                        int iHashCode7 = Long.hashCode(wceVar.T);
                        q2q q2qVarP7 = wceVar.p();
                        o7l o7lVarF7 = e78.F(wceVar, o7lVarN4);
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, mokVarC4, wa1Var);
                        h7z.f(wceVar, q2qVarP7, wa1Var2);
                        u.A(iHashCode7, wceVar, wa1Var3, wceVar, qa0Var);
                        h7z.f(wceVar, o7lVarF7, wa1Var4);
                        if (z7) {
                            wceVar.F0(-534989224);
                            pm9Var2 = pm9Var;
                            function7 = function0;
                            z(pm9Var2, function7, a930.k(l7lVar, f2), wceVar, (i7 >> 9) & 126);
                            z8 = false;
                            wceVar.w(false);
                        } else {
                            pm9Var2 = pm9Var;
                            function7 = function0;
                            z8 = false;
                            wceVar.F0(-534683626);
                            wceVar.w(false);
                        }
                        if (function4 == null) {
                            wceVar.F0(-534645683);
                        } else {
                            wceVar.F0(-1125625292);
                            function4.invoke(wceVar, Integer.valueOf((i7 >> 24) & 14));
                        }
                        wceVar.w(z8);
                        wceVar.w(true);
                        wceVar.w(z8);
                    } else {
                        wceVar.F0(690010358);
                        o7l o7lVarN5 = phw.n(l7lVar, y29.G);
                        i7 = i6;
                        mok mokVarC5 = rj3.c(jy9.g, false);
                        int iHashCode8 = Long.hashCode(wceVar.T);
                        q2q q2qVarP8 = wceVar.p();
                        o7l o7lVarF8 = e78.F(wceVar, o7lVarN5);
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, mokVarC5, wa1Var);
                        h7z.f(wceVar, q2qVarP8, wa1Var2);
                        u.A(iHashCode8, wceVar, wa1Var3, wceVar, qa0Var);
                        h7z.f(wceVar, o7lVarF8, wa1Var4);
                        if (z7) {
                            wceVar.F0(-534989224);
                            pm9Var2 = pm9Var;
                            function7 = function0;
                            z(pm9Var2, function7, a930.k(l7lVar, f2), wceVar, (i7 >> 9) & 126);
                            z8 = false;
                            wceVar.w(false);
                        } else {
                            pm9Var2 = pm9Var;
                            function7 = function0;
                            z8 = false;
                            wceVar.F0(-534683626);
                            wceVar.w(false);
                        }
                        if (function4 == null) {
                            wceVar.F0(-534645683);
                        } else {
                            wceVar.F0(-1125625292);
                            function4.invoke(wceVar, Integer.valueOf((i7 >> 24) & 14));
                        }
                        wceVar.w(z8);
                        wceVar.w(true);
                        wceVar.w(z8);
                    }
                    if (z2) {
                        wceVar.F0(690632218);
                        z5 = z;
                        E((i7 & 14) | ((i7 >> 12) & SyslogConstants.LOG_ALERT), wceVar, null, function1, z5);
                        z9 = false;
                        wceVar.w(false);
                    } else {
                        z9 = false;
                        z5 = z;
                        wceVar.F0(690783095);
                        wceVar.w(false);
                    }
                    wceVar.w(true);
                    wceVar.w(z9);
                }
                f3 = f2;
                o7lVar2 = l7lVar;
                function5 = function4;
            } else {
                z5 = z;
                wceVar.w0();
                f3 = f2;
                o7lVar2 = o7lVar;
                function5 = function4;
            }
            function6 = function5;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                final boolean z11 = z5;
                f6sVarE.d = new Function2() { // from class: whz
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        waj.H(z11, z2, z3, pm9Var2, function7, function1, o7lVar2, f3, function6, (rk5) obj, p45.i0(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i8 = 14155776 | i3;
        f2 = f;
        i4 = i2 & 256;
        if (i4 != 0) {
            if ((100663296 & i) == 0) {
                function3 = function2;
                if (wceVar.j(function3)) {
                    i5 = 67108864;
                } else {
                    i5 = 33554432;
                }
                i8 |= i5;
                function4 = function3;
            }
            if ((38347923 & i8) != 38347922) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (wceVar.t0(i8 & 1, z4)) {
                if (i9 != 0) {
                    f2 = 1.0f;
                }
                if (i4 != 0) {
                    function4 = null;
                }
                if (z3) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                l7lVar = l7l.b;
                if (z3) {
                    wceVar.F0(1725857981);
                    zfx.b.getClass();
                    e78.d(wceVar, phw.r(l7lVar, y29.C));
                    idu iduVarA4 = hdu.a(al6.c, jy9.m, wceVar, 54);
                    i6 = i8;
                    int iHashCode9 = Long.hashCode(wceVar.T);
                    q2q q2qVarP9 = wceVar.p();
                    o7l o7lVarF9 = e78.F(wceVar, l7lVar);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    wa1Var = ik5.g;
                    h7z.f(wceVar, iduVarA4, wa1Var);
                    wa1Var2 = ik5.f;
                    h7z.f(wceVar, q2qVarP9, wa1Var2);
                    Integer numValueOf4 = Integer.valueOf(iHashCode9);
                    wa1Var3 = ik5.j;
                    h7z.b(wceVar, numValueOf4, wa1Var3);
                    qa0Var = ik5.k;
                    h7z.e(wceVar, qa0Var);
                    z7 = z6;
                    wa1Var4 = ik5.d;
                    h7z.f(wceVar, o7lVarF9, wa1Var4);
                    if (z3) {
                        wceVar.F0(690010358);
                        o7l o7lVarN6 = phw.n(l7lVar, y29.G);
                        i7 = i6;
                        mok mokVarC6 = rj3.c(jy9.g, false);
                        int iHashCode10 = Long.hashCode(wceVar.T);
                        q2q q2qVarP10 = wceVar.p();
                        o7l o7lVarF10 = e78.F(wceVar, o7lVarN6);
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, mokVarC6, wa1Var);
                        h7z.f(wceVar, q2qVarP10, wa1Var2);
                        u.A(iHashCode10, wceVar, wa1Var3, wceVar, qa0Var);
                        h7z.f(wceVar, o7lVarF10, wa1Var4);
                        if (z7) {
                            wceVar.F0(-534989224);
                            pm9Var2 = pm9Var;
                            function7 = function0;
                            z(pm9Var2, function7, a930.k(l7lVar, f2), wceVar, (i7 >> 9) & 126);
                            z8 = false;
                            wceVar.w(false);
                        } else {
                            pm9Var2 = pm9Var;
                            function7 = function0;
                            z8 = false;
                            wceVar.F0(-534683626);
                            wceVar.w(false);
                        }
                        if (function4 == null) {
                            wceVar.F0(-534645683);
                        } else {
                            wceVar.F0(-1125625292);
                            function4.invoke(wceVar, Integer.valueOf((i7 >> 24) & 14));
                        }
                        wceVar.w(z8);
                        wceVar.w(true);
                        wceVar.w(z8);
                    } else {
                        wceVar.F0(690010358);
                        o7l o7lVarN7 = phw.n(l7lVar, y29.G);
                        i7 = i6;
                        mok mokVarC7 = rj3.c(jy9.g, false);
                        int iHashCode11 = Long.hashCode(wceVar.T);
                        q2q q2qVarP11 = wceVar.p();
                        o7l o7lVarF11 = e78.F(wceVar, o7lVarN7);
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, mokVarC7, wa1Var);
                        h7z.f(wceVar, q2qVarP11, wa1Var2);
                        u.A(iHashCode11, wceVar, wa1Var3, wceVar, qa0Var);
                        h7z.f(wceVar, o7lVarF11, wa1Var4);
                        if (z7) {
                            wceVar.F0(-534989224);
                            pm9Var2 = pm9Var;
                            function7 = function0;
                            z(pm9Var2, function7, a930.k(l7lVar, f2), wceVar, (i7 >> 9) & 126);
                            z8 = false;
                            wceVar.w(false);
                        } else {
                            pm9Var2 = pm9Var;
                            function7 = function0;
                            z8 = false;
                            wceVar.F0(-534683626);
                            wceVar.w(false);
                        }
                        if (function4 == null) {
                            wceVar.F0(-534645683);
                        } else {
                            wceVar.F0(-1125625292);
                            function4.invoke(wceVar, Integer.valueOf((i7 >> 24) & 14));
                        }
                        wceVar.w(z8);
                        wceVar.w(true);
                        wceVar.w(z8);
                    }
                    if (z2) {
                        wceVar.F0(690632218);
                        z5 = z;
                        E((i7 & 14) | ((i7 >> 12) & SyslogConstants.LOG_ALERT), wceVar, null, function1, z5);
                        z9 = false;
                        wceVar.w(false);
                    } else {
                        z9 = false;
                        z5 = z;
                        wceVar.F0(690783095);
                        wceVar.w(false);
                    }
                    wceVar.w(true);
                    wceVar.w(z9);
                } else {
                    wceVar.F0(1725857981);
                    zfx.b.getClass();
                    e78.d(wceVar, phw.r(l7lVar, y29.C));
                    idu iduVarA5 = hdu.a(al6.c, jy9.m, wceVar, 54);
                    i6 = i8;
                    int iHashCode12 = Long.hashCode(wceVar.T);
                    q2q q2qVarP12 = wceVar.p();
                    o7l o7lVarF12 = e78.F(wceVar, l7lVar);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    wa1Var = ik5.g;
                    h7z.f(wceVar, iduVarA5, wa1Var);
                    wa1Var2 = ik5.f;
                    h7z.f(wceVar, q2qVarP12, wa1Var2);
                    Integer numValueOf5 = Integer.valueOf(iHashCode12);
                    wa1Var3 = ik5.j;
                    h7z.b(wceVar, numValueOf5, wa1Var3);
                    qa0Var = ik5.k;
                    h7z.e(wceVar, qa0Var);
                    z7 = z6;
                    wa1Var4 = ik5.d;
                    h7z.f(wceVar, o7lVarF12, wa1Var4);
                    if (z3) {
                        wceVar.F0(690010358);
                        o7l o7lVarN8 = phw.n(l7lVar, y29.G);
                        i7 = i6;
                        mok mokVarC8 = rj3.c(jy9.g, false);
                        int iHashCode13 = Long.hashCode(wceVar.T);
                        q2q q2qVarP13 = wceVar.p();
                        o7l o7lVarF13 = e78.F(wceVar, o7lVarN8);
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, mokVarC8, wa1Var);
                        h7z.f(wceVar, q2qVarP13, wa1Var2);
                        u.A(iHashCode13, wceVar, wa1Var3, wceVar, qa0Var);
                        h7z.f(wceVar, o7lVarF13, wa1Var4);
                        if (z7) {
                            wceVar.F0(-534989224);
                            pm9Var2 = pm9Var;
                            function7 = function0;
                            z(pm9Var2, function7, a930.k(l7lVar, f2), wceVar, (i7 >> 9) & 126);
                            z8 = false;
                            wceVar.w(false);
                        } else {
                            pm9Var2 = pm9Var;
                            function7 = function0;
                            z8 = false;
                            wceVar.F0(-534683626);
                            wceVar.w(false);
                        }
                        if (function4 == null) {
                            wceVar.F0(-534645683);
                        } else {
                            wceVar.F0(-1125625292);
                            function4.invoke(wceVar, Integer.valueOf((i7 >> 24) & 14));
                        }
                        wceVar.w(z8);
                        wceVar.w(true);
                        wceVar.w(z8);
                    } else {
                        wceVar.F0(690010358);
                        o7l o7lVarN9 = phw.n(l7lVar, y29.G);
                        i7 = i6;
                        mok mokVarC9 = rj3.c(jy9.g, false);
                        int iHashCode14 = Long.hashCode(wceVar.T);
                        q2q q2qVarP14 = wceVar.p();
                        o7l o7lVarF14 = e78.F(wceVar, o7lVarN9);
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, mokVarC9, wa1Var);
                        h7z.f(wceVar, q2qVarP14, wa1Var2);
                        u.A(iHashCode14, wceVar, wa1Var3, wceVar, qa0Var);
                        h7z.f(wceVar, o7lVarF14, wa1Var4);
                        if (z7) {
                            wceVar.F0(-534989224);
                            pm9Var2 = pm9Var;
                            function7 = function0;
                            z(pm9Var2, function7, a930.k(l7lVar, f2), wceVar, (i7 >> 9) & 126);
                            z8 = false;
                            wceVar.w(false);
                        } else {
                            pm9Var2 = pm9Var;
                            function7 = function0;
                            z8 = false;
                            wceVar.F0(-534683626);
                            wceVar.w(false);
                        }
                        if (function4 == null) {
                            wceVar.F0(-534645683);
                        } else {
                            wceVar.F0(-1125625292);
                            function4.invoke(wceVar, Integer.valueOf((i7 >> 24) & 14));
                        }
                        wceVar.w(z8);
                        wceVar.w(true);
                        wceVar.w(z8);
                    }
                    if (z2) {
                        wceVar.F0(690632218);
                        z5 = z;
                        E((i7 & 14) | ((i7 >> 12) & SyslogConstants.LOG_ALERT), wceVar, null, function1, z5);
                        z9 = false;
                        wceVar.w(false);
                    } else {
                        z9 = false;
                        z5 = z;
                        wceVar.F0(690783095);
                        wceVar.w(false);
                    }
                    wceVar.w(true);
                    wceVar.w(z9);
                }
                f3 = f2;
                o7lVar2 = l7lVar;
                function5 = function4;
            } else {
                z5 = z;
                wceVar.w0();
                f3 = f2;
                o7lVar2 = o7lVar;
                function5 = function4;
            }
            function6 = function5;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                final boolean z12 = z5;
                f6sVarE.d = new Function2() { // from class: whz
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        waj.H(z12, z2, z3, pm9Var2, function7, function1, o7lVar2, f3, function6, (rk5) obj, p45.i0(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i8 |= 100663296;
        function4 = function2;
        if ((38347923 & i8) != 38347922) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (wceVar.t0(i8 & 1, z4)) {
            if (i9 != 0) {
                f2 = 1.0f;
            }
            if (i4 != 0) {
                function4 = null;
            }
            if (z3) {
                z6 = false;
            } else {
                z6 = false;
            }
            l7lVar = l7l.b;
            if (z3) {
                wceVar.F0(1725857981);
                zfx.b.getClass();
                e78.d(wceVar, phw.r(l7lVar, y29.C));
                idu iduVarA6 = hdu.a(al6.c, jy9.m, wceVar, 54);
                i6 = i8;
                int iHashCode15 = Long.hashCode(wceVar.T);
                q2q q2qVarP15 = wceVar.p();
                o7l o7lVarF15 = e78.F(wceVar, l7lVar);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                wa1Var = ik5.g;
                h7z.f(wceVar, iduVarA6, wa1Var);
                wa1Var2 = ik5.f;
                h7z.f(wceVar, q2qVarP15, wa1Var2);
                Integer numValueOf6 = Integer.valueOf(iHashCode15);
                wa1Var3 = ik5.j;
                h7z.b(wceVar, numValueOf6, wa1Var3);
                qa0Var = ik5.k;
                h7z.e(wceVar, qa0Var);
                z7 = z6;
                wa1Var4 = ik5.d;
                h7z.f(wceVar, o7lVarF15, wa1Var4);
                if (z3) {
                    wceVar.F0(690010358);
                    o7l o7lVarN10 = phw.n(l7lVar, y29.G);
                    i7 = i6;
                    mok mokVarC10 = rj3.c(jy9.g, false);
                    int iHashCode16 = Long.hashCode(wceVar.T);
                    q2q q2qVarP16 = wceVar.p();
                    o7l o7lVarF16 = e78.F(wceVar, o7lVarN10);
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC10, wa1Var);
                    h7z.f(wceVar, q2qVarP16, wa1Var2);
                    u.A(iHashCode16, wceVar, wa1Var3, wceVar, qa0Var);
                    h7z.f(wceVar, o7lVarF16, wa1Var4);
                    if (z7) {
                        wceVar.F0(-534989224);
                        pm9Var2 = pm9Var;
                        function7 = function0;
                        z(pm9Var2, function7, a930.k(l7lVar, f2), wceVar, (i7 >> 9) & 126);
                        z8 = false;
                        wceVar.w(false);
                    } else {
                        pm9Var2 = pm9Var;
                        function7 = function0;
                        z8 = false;
                        wceVar.F0(-534683626);
                        wceVar.w(false);
                    }
                    if (function4 == null) {
                        wceVar.F0(-534645683);
                    } else {
                        wceVar.F0(-1125625292);
                        function4.invoke(wceVar, Integer.valueOf((i7 >> 24) & 14));
                    }
                    wceVar.w(z8);
                    wceVar.w(true);
                    wceVar.w(z8);
                } else {
                    wceVar.F0(690010358);
                    o7l o7lVarN11 = phw.n(l7lVar, y29.G);
                    i7 = i6;
                    mok mokVarC11 = rj3.c(jy9.g, false);
                    int iHashCode17 = Long.hashCode(wceVar.T);
                    q2q q2qVarP17 = wceVar.p();
                    o7l o7lVarF17 = e78.F(wceVar, o7lVarN11);
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC11, wa1Var);
                    h7z.f(wceVar, q2qVarP17, wa1Var2);
                    u.A(iHashCode17, wceVar, wa1Var3, wceVar, qa0Var);
                    h7z.f(wceVar, o7lVarF17, wa1Var4);
                    if (z7) {
                        wceVar.F0(-534989224);
                        pm9Var2 = pm9Var;
                        function7 = function0;
                        z(pm9Var2, function7, a930.k(l7lVar, f2), wceVar, (i7 >> 9) & 126);
                        z8 = false;
                        wceVar.w(false);
                    } else {
                        pm9Var2 = pm9Var;
                        function7 = function0;
                        z8 = false;
                        wceVar.F0(-534683626);
                        wceVar.w(false);
                    }
                    if (function4 == null) {
                        wceVar.F0(-534645683);
                    } else {
                        wceVar.F0(-1125625292);
                        function4.invoke(wceVar, Integer.valueOf((i7 >> 24) & 14));
                    }
                    wceVar.w(z8);
                    wceVar.w(true);
                    wceVar.w(z8);
                }
                if (z2) {
                    wceVar.F0(690632218);
                    z5 = z;
                    E((i7 & 14) | ((i7 >> 12) & SyslogConstants.LOG_ALERT), wceVar, null, function1, z5);
                    z9 = false;
                    wceVar.w(false);
                } else {
                    z9 = false;
                    z5 = z;
                    wceVar.F0(690783095);
                    wceVar.w(false);
                }
                wceVar.w(true);
                wceVar.w(z9);
            } else {
                wceVar.F0(1725857981);
                zfx.b.getClass();
                e78.d(wceVar, phw.r(l7lVar, y29.C));
                idu iduVarA7 = hdu.a(al6.c, jy9.m, wceVar, 54);
                i6 = i8;
                int iHashCode18 = Long.hashCode(wceVar.T);
                q2q q2qVarP18 = wceVar.p();
                o7l o7lVarF18 = e78.F(wceVar, l7lVar);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                wa1Var = ik5.g;
                h7z.f(wceVar, iduVarA7, wa1Var);
                wa1Var2 = ik5.f;
                h7z.f(wceVar, q2qVarP18, wa1Var2);
                Integer numValueOf7 = Integer.valueOf(iHashCode18);
                wa1Var3 = ik5.j;
                h7z.b(wceVar, numValueOf7, wa1Var3);
                qa0Var = ik5.k;
                h7z.e(wceVar, qa0Var);
                z7 = z6;
                wa1Var4 = ik5.d;
                h7z.f(wceVar, o7lVarF18, wa1Var4);
                if (z3) {
                    wceVar.F0(690010358);
                    o7l o7lVarN12 = phw.n(l7lVar, y29.G);
                    i7 = i6;
                    mok mokVarC12 = rj3.c(jy9.g, false);
                    int iHashCode19 = Long.hashCode(wceVar.T);
                    q2q q2qVarP19 = wceVar.p();
                    o7l o7lVarF19 = e78.F(wceVar, o7lVarN12);
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC12, wa1Var);
                    h7z.f(wceVar, q2qVarP19, wa1Var2);
                    u.A(iHashCode19, wceVar, wa1Var3, wceVar, qa0Var);
                    h7z.f(wceVar, o7lVarF19, wa1Var4);
                    if (z7) {
                        wceVar.F0(-534989224);
                        pm9Var2 = pm9Var;
                        function7 = function0;
                        z(pm9Var2, function7, a930.k(l7lVar, f2), wceVar, (i7 >> 9) & 126);
                        z8 = false;
                        wceVar.w(false);
                    } else {
                        pm9Var2 = pm9Var;
                        function7 = function0;
                        z8 = false;
                        wceVar.F0(-534683626);
                        wceVar.w(false);
                    }
                    if (function4 == null) {
                        wceVar.F0(-534645683);
                    } else {
                        wceVar.F0(-1125625292);
                        function4.invoke(wceVar, Integer.valueOf((i7 >> 24) & 14));
                    }
                    wceVar.w(z8);
                    wceVar.w(true);
                    wceVar.w(z8);
                } else {
                    wceVar.F0(690010358);
                    o7l o7lVarN13 = phw.n(l7lVar, y29.G);
                    i7 = i6;
                    mok mokVarC13 = rj3.c(jy9.g, false);
                    int iHashCode110 = Long.hashCode(wceVar.T);
                    q2q q2qVarP110 = wceVar.p();
                    o7l o7lVarF110 = e78.F(wceVar, o7lVarN13);
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC13, wa1Var);
                    h7z.f(wceVar, q2qVarP110, wa1Var2);
                    u.A(iHashCode110, wceVar, wa1Var3, wceVar, qa0Var);
                    h7z.f(wceVar, o7lVarF110, wa1Var4);
                    if (z7) {
                        wceVar.F0(-534989224);
                        pm9Var2 = pm9Var;
                        function7 = function0;
                        z(pm9Var2, function7, a930.k(l7lVar, f2), wceVar, (i7 >> 9) & 126);
                        z8 = false;
                        wceVar.w(false);
                    } else {
                        pm9Var2 = pm9Var;
                        function7 = function0;
                        z8 = false;
                        wceVar.F0(-534683626);
                        wceVar.w(false);
                    }
                    if (function4 == null) {
                        wceVar.F0(-534645683);
                    } else {
                        wceVar.F0(-1125625292);
                        function4.invoke(wceVar, Integer.valueOf((i7 >> 24) & 14));
                    }
                    wceVar.w(z8);
                    wceVar.w(true);
                    wceVar.w(z8);
                }
                if (z2) {
                    wceVar.F0(690632218);
                    z5 = z;
                    E((i7 & 14) | ((i7 >> 12) & SyslogConstants.LOG_ALERT), wceVar, null, function1, z5);
                    z9 = false;
                    wceVar.w(false);
                } else {
                    z9 = false;
                    z5 = z;
                    wceVar.F0(690783095);
                    wceVar.w(false);
                }
                wceVar.w(true);
                wceVar.w(z9);
            }
            f3 = f2;
            o7lVar2 = l7lVar;
            function5 = function4;
        } else {
            z5 = z;
            wceVar.w0();
            f3 = f2;
            o7lVar2 = o7lVar;
            function5 = function4;
        }
        function6 = function5;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final boolean z13 = z5;
            f6sVarE.d = new Function2() { // from class: whz
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    waj.H(z13, z2, z3, pm9Var2, function7, function1, o7lVar2, f3, function6, (rk5) obj, p45.i0(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }

    public static final void I(cu00 cu00Var, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        String str;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-407461950);
        int i2 = i | (wceVar.j(cu00Var) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarE, py8.d.d(wceVar), pwt.b(y29.m));
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = u.d(wceVar);
            }
            o7l o7lVarB = b.b(o7lVarN, (lgl) objO0, null, false, uq50.d0(wceVar, R.string.trip_assistant_history_item_click_label), new put(0), function0, 4);
            zfx.b.getClass();
            float f = y29.E;
            o7l o7lVarG0 = ut3.G0(o7lVarB, f, f);
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG0);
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
            uvh uvhVarC = sh5.c(wceVar, o7lVarF, wa1Var4, 1.0f, true);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, uvhVarC);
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
            vlf vlfVar = vlf.u;
            String str2 = cu00Var.b;
            if (str2 == null) {
                str2 = "";
            }
            o7lVar = l7lVar;
            vlfVar.J(new apy(str2), null, null, l29.d, viy.Size100, 0, 0, null, null, null, wceVar, 24576, 998);
            Instant instant = cu00Var.c;
            if (instant != null) {
                str = DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM).withZone(ZoneId.systemDefault()).format(instant);
                str.getClass();
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            vlfVar.I(new apy(str), null, null, o29.d, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            ofjVar.o(bx8.z, null, null, null, null, wceVar, 48, 28);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        o7l o7lVar2 = o7lVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zgy(cu00Var, function0, o7lVar2, i, (byte) 19);
        }
    }

    public static final void J(hu00 hu00Var, Function1 function1, Function0 function0, Function0 function2, o7l o7lVar, rk5 rk5Var, int i) {
        hu00Var.getClass();
        function1.getClass();
        function0.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1498528578);
        int i2 = i | (wceVar.h(hu00Var) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024) | (wceVar.h(o7lVar) ? 16384 : 8192);
        if (!wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            wceVar.w0();
        } else if (hu00Var.equals(gu00.a)) {
            wceVar.F0(-1271909905);
            iaj.M(o7lVar, wceVar, (i2 >> 12) & 14);
            wceVar.w(false);
        } else if (hu00Var.equals(du00.a)) {
            f6j.i(R.drawable.illustration_denali_tent, yjx.h(-774396206, R.string.trip_assistant_history_empty_title, wceVar), new bpy(R.string.trip_assistant_history_empty_description), new bpy(R.string.trip_assistant_history_empty_cta), phw.d(o7lVar, 1.0f), function2, null, 0.0f, wceVar, (i2 << 6) & 458752, 192);
            wceVar.w(false);
        } else if (hu00Var.equals(eu00.a)) {
            f6j.i(R.drawable.illustration_denali_tent, yjx.h(-773922061, R.string.trip_assistant_history_error_title, wceVar), new bpy(R.string.trip_assistant_history_error_description), new bpy(R.string.retry), phw.d(o7lVar, 1.0f), function0, null, 0.0f, wceVar, (i2 << 9) & 458752, 192);
            wceVar.w(false);
        } else {
            if (!(hu00Var instanceof fu00)) {
                throw yjx.p(wceVar, -1271910227, false);
            }
            wceVar.F0(-1271876660);
            o7l o7lVarD = phw.d(o7lVar, 1.0f);
            zfx.b.getClass();
            float f = y29.E;
            float f2 = y29.G;
            cso csoVar = new cso(f, f2, f, f2);
            boolean z = ((i2 & 14) == 4) | ((i2 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new zd00(hu00Var, function1, HttpConstants.CR);
                wceVar.R0(objO0);
            }
            p45.d(o7lVarD, null, csoVar, null, null, null, false, null, (Function1) objO0, wceVar, 0, 506);
            wceVar = wceVar;
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wlx((Object) hu00Var, function1, (Object) function0, (Object) function2, (Object) o7lVar, i, (byte) 10);
        }
    }

    public static final void K(w820 w820Var, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function2 function5, Function1 function6, Function0 function0, Function0 function7, Function0 function8, Function0 function9, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        int i3;
        w820 w820Var2 = w820Var;
        w820Var2.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        function6.getClass();
        function0.getClass();
        function7.getClass();
        function8.getClass();
        function9.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-108297868);
        int i4 = i | (wceVar.h(w820Var2) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128) | (wceVar.j(function3) ? 2048 : 1024) | (wceVar.j(function4) ? 16384 : 8192) | (wceVar.j(function5) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.j(function6) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.j(function0) ? 8388608 : 4194304) | (wceVar.j(function7) ? 67108864 : 33554432);
        if ((i & 805306368) == 0) {
            i4 |= wceVar.j(function8) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i3 = i2 | (wceVar.j(function9) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i4 & 1, ((i4 & 306783379) == 306783378 && (i3 & 19) == 18) ? false : true)) {
            int i5 = w820Var2.g;
            boolean z = (i4 & 14) == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new gc10((Object) w820Var2, (byte) 7);
                wceVar.R0(objO0);
            }
            yp8 yp8VarB = k0p.b(i5, 0, 2, wceVar, (Function0) objO0);
            boolean zH = wceVar.h(yp8VarB) | ((i4 & 896) == 256);
            Object objO1 = wceVar.o0();
            Continuation continuation = null;
            if (zH || objO1 == pk5Var) {
                objO1 = new dg(yp8VarB, function2, continuation, (byte) 3);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, yp8VarB, (Function2) objO1);
            Unit unit = Unit.a;
            boolean z2 = (i4 & 1879048192) == 536870912;
            Object objO2 = wceVar.o0();
            if (z2 || objO2 == pk5Var) {
                objO2 = new mc5(function8, continuation, (byte) 23);
                wceVar.R0(objO2);
            }
            isg.k(wceVar, unit, (Function2) objO2);
            w5x w5xVarA = qgw.a(w820Var2.b.c(wceVar), uq50.o0(100, 0, wx9.d, 2), null, wceVar, 0, 12);
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO3);
            }
            uhl uhlVar = (uhl) objO3;
            w820Var2 = w820Var;
            egc.w.s(phw.d(o7lVar, 1.0f), szr.K(-803897258, wceVar, new o5w(yp8VarB, w820Var, function1, w5xVarA, (byte) 5)), szr.K(-2035189801, wceVar, new kqf(w820Var2, function3, function4, function5, function6, function0, function9, uhlVar)), new yfg(sjk.e((Pair[]) Arrays.copyOf(new Pair[]{new Pair(f7w.Collapsed, new o6w(0.33f)), new Pair(f7w.Expanded, k6w.b)}, 2))), szr.K(-202807591, wceVar, new htz(function7, w820Var2, uhlVar, (byte) 5)), null, null, false, false, null, null, null, null, null, wceVar, 25008, 16352);
            wceVar = wceVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dz10(w820Var2, function1, function2, function3, function4, function5, function6, function0, function7, function8, function9, o7lVar, i, i2);
        }
    }

    public static final void L(SpannableStringBuilder spannableStringBuilder, int i, int i2, CharacterStyle... characterStyleArr) {
        for (CharacterStyle characterStyle : characterStyleArr) {
            spannableStringBuilder.setSpan(characterStyle, i, i2, 17);
        }
    }

    public static final w5x M(c6x c6xVar, rk5 rk5Var) {
        c6xVar.getClass();
        uhl uhlVarU = hvo.u(c6xVar, rk5Var, 0);
        wce wceVar = (wce) rk5Var;
        boolean zH = wceVar.h(uhlVarU);
        Object objO0 = wceVar.o0();
        if (zH || objO0 == qk5.a) {
            objO0 = pqw.b(new rd1(uhlVarU, (byte) 25));
            wceVar.R0(objO0);
        }
        return (w5x) objO0;
    }

    public static final mko N(List list, qlo qloVar) {
        Object next;
        list.getClass();
        qloVar.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Z((mko) next) == qloVar) {
                return (mko) next;
            }
        }
        next = null;
        return (mko) next;
    }

    public static String O(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (xmlPullParser.getAttributeName(i).equals(str)) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }

    public static final String P(wrs wrsVar) {
        if (wrsVar != null) {
            if (wrsVar instanceof ors) {
                return d6e.B("Android(tier=", zvz.E(((ors) wrsVar).b), ")");
            }
            if (wrsVar instanceof srs) {
                return d6e.B("IOS(tier=", zvz.E(((srs) wrsVar).b), ")");
            }
            if (wrsVar instanceof vrs) {
                return d6e.B("Web(tier=", zvz.E(((vrs) wrsVar).b), ")");
            }
        }
        k530.a();
        return null;
    }

    public static final tra Q(ll20 ll20Var) {
        swf swfVar = new swf((byte) 1);
        pu10 pu10Var = new pu10((byte) 11);
        uos uosVar = tos.a;
        swfVar.w(uosVar.b(tra.class), pu10Var);
        Unit unit = Unit.a;
        kk kkVarX = swfVar.x();
        fw6 fw6Var = fw6.b;
        ll20Var.getClass();
        fw6Var.getClass();
        return (tra) euw.m(new euw(ll20Var, kkVarX, fw6Var), uosVar.b(tra.class));
    }

    public static final void R(nxq nxqVar, Function1 function1, Function0 function0, Function1 function2) {
        if (nxqVar instanceof kxq) {
            function1.invoke(((kxq) nxqVar).a);
            return;
        }
        if (Intrinsics.f(nxqVar, lxq.a)) {
            function0.invoke();
        } else if (nxqVar instanceof mxq) {
            function2.invoke(((mxq) nxqVar).a);
        } else {
            k530.a();
        }
    }

    public static final int S(q4l q4lVar) {
        return System.identityHashCode(q4lVar);
    }

    public static final int T(obv obvVar, byte b2, int i, int i2) {
        if (i < 0 || i >= obvVar.b()) {
            wg3.l(String.valueOf(i));
            return 0;
        }
        if (i > i2 || i2 > obvVar.b()) {
            wg3.l(String.valueOf(i2));
            return 0;
        }
        int i3 = obvVar.b;
        byte[] bArr = obvVar.a;
        while (i < i2) {
            if (bArr[i3 + i] == b2) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final boolean U(obv obvVar) {
        obvVar.getClass();
        return obvVar.b() == 0;
    }

    public static boolean V(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals(str);
    }

    public static boolean W(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals(str);
    }

    public static SpannableString X(ArrayList arrayList, CharSequence charSequence) throws IOException {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CollectionsKt.Z(arrayList, spannableStringBuilder, charSequence, "", "", "...", null);
        return new SpannableString(spannableStringBuilder);
    }

    public static final htr Y(htr htrVar) {
        float f = htrVar.a;
        float f2 = htrVar.b;
        float f3 = htrVar.c;
        float f4 = htrVar.d;
        float fSqrt = 1.0f / ((float) Math.sqrt((f4 * f4) + ((f3 * f3) + ((f2 * f2) + (f * f)))));
        return new htr(f * fSqrt, f2 * fSqrt, f3 * fSqrt, f4 * fSqrt);
    }

    public static final qlo Z(mko mkoVar) {
        Object next;
        mkoVar.getClass();
        Iterator<E> it = qlo.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.f(((qlo) next).name(), mkoVar.a));
        qlo qloVar = (qlo) next;
        if (qloVar == null || qej.P(qloVar) == null) {
            return null;
        }
        return qloVar;
    }

    public static final void a(eg egVar, o7l o7lVar, float f, va4 va4Var, Function2 function2, Function0 function0, Function0 function1, Function0 function3, rk5 rk5Var, int i, int i2) {
        float f2;
        int i3;
        Function2 function4;
        int i4;
        wce wceVar;
        va4 va4Var2;
        Function0 function5;
        float f3;
        Function2 function6;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(444717014);
        int i5 = (wceVar2.h(egVar) ? 4 : 2) | i | (wceVar2.h(o7lVar) ? 32 : 16);
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 = i5 | 384;
            f2 = f;
        } else {
            f2 = f;
            i3 = i5 | (wceVar2.e(f2) ? 256 : 128);
        }
        int i7 = i2 & 8;
        if (i7 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= wceVar2.f(va4Var == null ? -1 : va4Var.ordinal()) ? 2048 : 1024;
        }
        int i8 = i2 & 16;
        if (i8 != 0) {
            i4 = i3 | 24576;
            function4 = function2;
        } else {
            function4 = function2;
            i4 = i3 | (wceVar2.j(function4) ? 16384 : 8192);
        }
        int i9 = i4 | 196608 | (wceVar2.j(function1) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.j(function3) ? 8388608 : 4194304);
        if (wceVar2.t0(i9 & 1, (4793491 & i9) != 4793490)) {
            float f4 = i6 != 0 ? 1.0f : f2;
            va4 va4Var3 = i7 != 0 ? va4.Large : va4Var;
            Function2 function7 = i8 != 0 ? null : function4;
            Object objO0 = wceVar2.o0();
            byte b2 = 6;
            if (objO0 == qk5.a) {
                objO0 = new e3z(b2);
                wceVar2.R0(objO0);
            }
            Function0 function8 = (Function0) objO0;
            c6x c6xVar = egVar.g;
            String str = egVar.b;
            int i10 = ((i9 << 18) & 29360128) | ((i9 << 21) & 1879048192);
            int i11 = i9 >> 6;
            wceVar = wceVar2;
            d(egVar.d, new apy(str), new apy(str), egVar.f, false, true, (pm9) ut3.d0(c6xVar, wceVar2, 0).getValue(), o7lVar, false, f4, 0.0f, va4Var3, function7, function8, function1, function3, szr.K(-1121734531, wceVar2, new x4u(egVar, (byte) 14)), wceVar, i10, (i11 & SyslogConstants.LOG_ALERT) | 1572864 | (i11 & 896) | 3072 | (57344 & i11) | (i11 & 458752), 1280);
            f3 = f4;
            va4Var2 = va4Var3;
            function6 = function7;
            function5 = function8;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            va4Var2 = va4Var;
            function5 = function0;
            f3 = f2;
            function6 = function4;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xhz(egVar, o7lVar, f3, va4Var2, function6, function5, function1, function3, i, i2, (byte) 0);
        }
    }

    public static final void a0(Bundle bundle, Bundle bundle2) {
        bundle2.getClass();
        bundle.putAll(bundle2);
    }

    public static final void b(boolean z, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1097530829);
        int i2 = (wceVar.i(z) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            View view = (View) wceVar.n(AndroidCompositionLocals_androidKt.f);
            boolean zD = szr.D(wceVar);
            Boolean boolValueOf = Boolean.valueOf(zD);
            Boolean boolValueOf2 = Boolean.valueOf(z);
            boolean zJ = wceVar.j(view) | wceVar.i(zD) | ((i2 & 14) == 4);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new a10(view, zD, z, (Continuation) null);
                wceVar.R0(objO0);
            }
            isg.l(view, boolValueOf, boolValueOf2, (Function2) objO0, wceVar);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e54((byte) 6, i, z);
        }
    }

    public static final void b0(Bundle bundle, String str, boolean z) {
        str.getClass();
        bundle.putBoolean(str, z);
    }

    public static final void c(yhz yhzVar, pm9 pm9Var, o7l o7lVar, Function0 function0, Function0 function1, Function0 function2, rk5 rk5Var, int i) {
        int i2;
        pm9 pm9Var2;
        Function0 function3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1000616904);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(yhzVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.e(64.0f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            pm9Var2 = pm9Var;
            i2 |= wceVar.h(pm9Var2) ? 256 : 128;
        } else {
            pm9Var2 = pm9Var;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            function3 = function0;
            i2 |= wceVar.j(function3) ? 16384 : 8192;
        } else {
            function3 = function0;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar.j(function2) ? 1048576 : 524288;
        }
        if (wceVar.t0(i2 & 1, (599187 & i2) != 599186)) {
            o7l o7lVarT = e78.T(o7lVar, "TrailCardListItem.Root");
            boolean z = (3670016 & i2) == 1048576;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new eaw(function2, (byte) 10);
                wceVar.R0(objO0);
            }
            o7l o7lVarE = phw.e(b.c(o7lVarT, false, null, null, (Function0) objO0, 15), 1.0f);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            l7l l7lVar = l7l.b;
            A(yhzVar, phw.n(l7lVar, 64.0f), wceVar, i2 & 14);
            zfx.b.getClass();
            e78.d(wceVar, phw.r(l7lVar, y29.D));
            mbj.S(yhzVar.c, yhzVar.b, yhzVar.d.c(wceVar, 0), yhzVar.e.c(wceVar, 0), yhzVar.f, new uvh(1.0f, true), yhzVar.m, wceVar, 0);
            int i3 = i2 << 3;
            H(yhzVar.h, yhzVar.k, yhzVar.l, pm9Var2, function1, function3, null, 0.0f, null, wceVar, ((i2 >> 3) & 57344) | (i3 & 7168) | (i3 & 458752), 448);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yr((Object) yhzVar, (Object) pm9Var, (Object) o7lVar, (Object) function0, (Object) function1, (Object) function2, i, (byte) 18);
        }
    }

    public static final void c0(Bundle bundle, String str, int i) {
        str.getClass();
        bundle.putInt(str, i);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0152  */
    /* JADX WARN: Code duplicated, block: B:110:0x015a  */
    /* JADX WARN: Code duplicated, block: B:111:0x015d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0162  */
    /* JADX WARN: Code duplicated, block: B:116:0x0168  */
    /* JADX WARN: Code duplicated, block: B:118:0x0170  */
    /* JADX WARN: Code duplicated, block: B:120:0x0175  */
    /* JADX WARN: Code duplicated, block: B:123:0x017b  */
    /* JADX WARN: Code duplicated, block: B:125:0x0183  */
    /* JADX WARN: Code duplicated, block: B:127:0x0188  */
    /* JADX WARN: Code duplicated, block: B:130:0x018e  */
    /* JADX WARN: Code duplicated, block: B:132:0x0194  */
    /* JADX WARN: Code duplicated, block: B:136:0x019c  */
    /* JADX WARN: Code duplicated, block: B:138:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:146:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:149:0x01c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:150:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:151:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:153:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:154:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:156:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:157:0x01da  */
    /* JADX WARN: Code duplicated, block: B:160:0x0206  */
    /* JADX WARN: Code duplicated, block: B:165:0x0211  */
    /* JADX WARN: Code duplicated, block: B:168:0x0259  */
    /* JADX WARN: Code duplicated, block: B:169:0x025d  */
    /* JADX WARN: Code duplicated, block: B:172:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:173:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:175:0x037c  */
    /* JADX WARN: Code duplicated, block: B:178:0x038a  */
    /* JADX WARN: Code duplicated, block: B:180:? A[RETURN, SYNTHETIC] */
    public static final void d(final String str, final apy apyVar, final cpy cpyVar, final boolean z, final boolean z2, final boolean z3, final pm9 pm9Var, final o7l o7lVar, boolean z4, final float f, float f2, va4 va4Var, final Function2 function2, final Function0 function0, final Function0 function1, final Function0 function3, final gh5 gh5Var, rk5 rk5Var, final int i, final int i2, final int i3) {
        int i4;
        boolean z5;
        int i5;
        int i6;
        boolean z6;
        final float f3;
        final va4 va4Var2;
        final boolean z7;
        f6s f6sVarE;
        boolean z8;
        float f4;
        va4 va4Var3;
        boolean z9;
        Object objO0;
        vuh vuhVar;
        int i7;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-463602167);
        if ((i & 6) == 0) {
            i4 = (wceVar.h(str) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= wceVar.h(apyVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= wceVar.h(cpyVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= wceVar.i(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= wceVar.i(z2) ? 16384 : 8192;
        }
        int i8 = i & 196608;
        int i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        if (i8 == 0) {
            i4 |= wceVar.i(z3) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i4 |= wceVar.h(pm9Var) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i4 |= wceVar.h(o7lVar) ? 8388608 : 4194304;
        }
        int i10 = i3 & 256;
        if (i10 != 0) {
            i4 |= 100663296;
            z5 = z4;
        } else {
            z5 = z4;
            if ((i & 100663296) == 0) {
                i4 |= wceVar.i(z5) ? 67108864 : 33554432;
            }
        }
        if ((i & 805306368) == 0) {
            i4 |= wceVar.e(f) ? 536870912 : 268435456;
        }
        int i11 = i3 & 1024;
        if (i11 != 0) {
            i5 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i5 = i2 | (wceVar.e(f2) ? 4 : 2);
        } else {
            i5 = i2;
        }
        int i12 = i3 & 2048;
        if (i12 == 0) {
            if ((i2 & 48) == 0) {
                i5 |= wceVar.f(va4Var == null ? -1 : va4Var.ordinal()) ? 32 : 16;
            }
            if ((i2 & 384) != 0) {
                if (wceVar.j(function2)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            if ((i2 & 3072) != 0) {
                i5 |= wceVar.j(function0) ? 2048 : 1024;
            }
            if ((i2 & 24576) != 0) {
                i5 |= wceVar.j(function1) ? 16384 : 8192;
            }
            if ((i2 & 196608) == 0) {
                if (wceVar.j(function3)) {
                    i9 = 131072;
                }
                i5 |= i9;
            }
            if ((i2 & 1572864) == 0) {
                i5 |= wceVar.j(gh5Var) ? 1048576 : 524288;
            }
            i6 = i5;
            if ((i4 & 306783379) == 306783378 || (i6 & 599187) != 599186) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (wceVar.t0(i4 & 1, z6)) {
                if (i10 != 0) {
                    z8 = false;
                } else {
                    z8 = z5;
                }
                if (i11 != 0) {
                    f4 = 1.0f;
                } else {
                    f4 = f2;
                }
                if (i12 != 0) {
                    va4Var3 = va4.Large;
                } else {
                    va4Var3 = va4Var;
                }
                o7l o7lVarT = e78.T(o7lVar, "TrailCardListItem.Root");
                mx8 mx8Var = zfx.a;
                va4 va4Var4 = va4Var3;
                o7l o7lVarN = yg8.n(o7lVarT, py8.d.d(wceVar), bb20.k);
                String strH = cy3.h(R.string.list_item_click_label, 0, wceVar);
                put putVar = new put(0);
                z9 = (i6 & 458752) == 131072;
                objO0 = wceVar.o0();
                if (z9 || objO0 == qk5.a) {
                    objO0 = new eaw(function3, (byte) 9);
                    wceVar.R0(objO0);
                }
                o7l o7lVarE = phw.e(b.c(o7lVarN, false, strH, putVar, (Function0) objO0, 9), 1.0f);
                idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarE);
                jk5.j0.getClass();
                vuhVar = ik5.b;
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
                int i13 = i4;
                wa1 wa1Var4 = ik5.d;
                h7z.f(wceVar, o7lVarF, wa1Var4);
                float fM664getCardImageSizeD9Ej5fM = va4Var4.m664getCardImageSizeD9Ej5fM();
                l7l l7lVar = l7l.b;
                int i14 = i13 >> 3;
                B(str, cpyVar, z8, phw.n(l7lVar, fM664getCardImageSizeD9Ej5fM), f4, wceVar, (i13 & 14) | (i14 & SyslogConstants.LOG_ALERT) | ((i13 >> 18) & 896) | ((i6 << 12) & 57344), 0);
                boolean z10 = z8;
                float f5 = f4;
                zfx.b.getClass();
                e78.d(wceVar, phw.r(l7lVar, y29.D));
                uvh uvhVar = new uvh(1.0f, true);
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 48);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, uvhVar);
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
                vlf.u.J(apyVar, null, null, null, viy.Size200, 2, 2, null, Boolean.TRUE, null, wceVar, (i14 & 14) | 102457344, 654);
                e78.d(wceVar, phw.g(l7lVar, y29.A));
                gh5Var.invoke(y05.a, wceVar, Integer.valueOf(((i6 >> 15) & SyslogConstants.LOG_ALERT) | 6));
                wceVar.w(true);
                H(z, z2, z3, pm9Var, function1, function0, null, f, function2, wceVar, ((i13 >> 9) & 8190) | (i6 & 57344) | ((i6 << 6) & 458752) | ((i13 >> 6) & 29360128) | (234881024 & (i6 << 18)), 64);
                wceVar = wceVar;
                wceVar.w(true);
                va4Var2 = va4Var4;
                z7 = z10;
                f3 = f5;
            } else {
                wceVar.w0();
                f3 = f2;
                va4Var2 = va4Var;
                z7 = z5;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: uhz
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i | 1);
                        int iI1 = p45.i0(i2);
                        waj.d(str, apyVar, cpyVar, z, z2, z3, pm9Var, o7lVar, z7, f, f3, va4Var2, function2, function0, function1, function3, gh5Var, (rk5) obj, iI0, iI1, i3);
                        return Unit.a;
                    }
                };
            }
        }
        i5 |= 48;
        if ((i2 & 384) != 0) {
            if (wceVar.j(function2)) {
                i7 = 256;
            } else {
                i7 = 128;
            }
            i5 |= i7;
        }
        if ((i2 & 3072) != 0) {
            i5 |= wceVar.j(function0) ? 2048 : 1024;
        }
        if ((i2 & 24576) != 0) {
            i5 |= wceVar.j(function1) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            if (wceVar.j(function3)) {
                i9 = 131072;
            }
            i5 |= i9;
        }
        if ((i2 & 1572864) == 0) {
            i5 |= wceVar.j(gh5Var) ? 1048576 : 524288;
        }
        i6 = i5;
        if ((i4 & 306783379) == 306783378) {
            z6 = true;
        } else {
            z6 = true;
        }
        if (wceVar.t0(i4 & 1, z6)) {
            if (i10 != 0) {
                z8 = false;
            } else {
                z8 = z5;
            }
            if (i11 != 0) {
                f4 = 1.0f;
            } else {
                f4 = f2;
            }
            if (i12 != 0) {
                va4Var3 = va4.Large;
            } else {
                va4Var3 = va4Var;
            }
            o7l o7lVarT2 = e78.T(o7lVar, "TrailCardListItem.Root");
            mx8 mx8Var2 = zfx.a;
            va4 va4Var5 = va4Var3;
            o7l o7lVarN2 = yg8.n(o7lVarT2, py8.d.d(wceVar), bb20.k);
            String strH2 = cy3.h(R.string.list_item_click_label, 0, wceVar);
            put putVar2 = new put(0);
            if ((i6 & 458752) == 131072) {
            }
            objO0 = wceVar.o0();
            if (z9) {
                objO0 = new eaw(function3, (byte) 9);
                wceVar.R0(objO0);
            } else {
                objO0 = new eaw(function3, (byte) 9);
                wceVar.R0(objO0);
            }
            o7l o7lVarE2 = phw.e(b.c(o7lVarN2, false, strH2, putVar2, (Function0) objO0, 9), 1.0f);
            idu iduVarA2 = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarE2);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var5 = ik5.g;
            h7z.f(wceVar, iduVarA2, wa1Var5);
            wa1 wa1Var6 = ik5.f;
            h7z.f(wceVar, q2qVarP3, wa1Var6);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            wa1 wa1Var7 = ik5.j;
            h7z.b(wceVar, numValueOf2, wa1Var7);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar, qa0Var2);
            int i15 = i4;
            wa1 wa1Var8 = ik5.d;
            h7z.f(wceVar, o7lVarF3, wa1Var8);
            float fM664getCardImageSizeD9Ej5fM2 = va4Var5.m664getCardImageSizeD9Ej5fM();
            l7l l7lVar2 = l7l.b;
            int i16 = i15 >> 3;
            B(str, cpyVar, z8, phw.n(l7lVar2, fM664getCardImageSizeD9Ej5fM2), f4, wceVar, (i15 & 14) | (i16 & SyslogConstants.LOG_ALERT) | ((i15 >> 18) & 896) | ((i6 << 12) & 57344), 0);
            boolean z11 = z8;
            float f6 = f4;
            zfx.b.getClass();
            e78.d(wceVar, phw.r(l7lVar2, y29.D));
            uvh uvhVar2 = new uvh(1.0f, true);
            x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar, 48);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, uvhVar2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var5);
            h7z.f(wceVar, q2qVarP4, wa1Var6);
            u.A(iHashCode4, wceVar, wa1Var7, wceVar, qa0Var2);
            h7z.f(wceVar, o7lVarF4, wa1Var8);
            vlf.u.J(apyVar, null, null, null, viy.Size200, 2, 2, null, Boolean.TRUE, null, wceVar, (i16 & 14) | 102457344, 654);
            e78.d(wceVar, phw.g(l7lVar2, y29.A));
            gh5Var.invoke(y05.a, wceVar, Integer.valueOf(((i6 >> 15) & SyslogConstants.LOG_ALERT) | 6));
            wceVar.w(true);
            H(z, z2, z3, pm9Var, function1, function0, null, f, function2, wceVar, ((i15 >> 9) & 8190) | (i6 & 57344) | ((i6 << 6) & 458752) | ((i15 >> 6) & 29360128) | (234881024 & (i6 << 18)), 64);
            wceVar = wceVar;
            wceVar.w(true);
            va4Var2 = va4Var5;
            z7 = z11;
            f3 = f6;
        } else {
            wceVar.w0();
            f3 = f2;
            va4Var2 = va4Var;
            z7 = z5;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: uhz
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i | 1);
                    int iI1 = p45.i0(i2);
                    waj.d(str, apyVar, cpyVar, z, z2, z3, pm9Var, o7lVar, z7, f, f3, va4Var2, function2, function0, function1, function3, gh5Var, (rk5) obj, iI0, iI1, i3);
                    return Unit.a;
                }
            };
        }
    }

    public static final void d0(Bundle bundle, String str, List list) {
        str.getClass();
        list.getClass();
        bundle.putParcelableArrayList(str, mbj.p0(list));
    }

    public static final void e(String str, Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        Function0 function2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1762746944);
        int i2 = (wceVar.h(str) ? 4 : 2) | i | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            function2 = function1;
            ss4.i.c(function2, null, null, szr.K(1340413089, wceVar, new w4w(str, function1, function0)), wceVar, 3078, 6);
        } else {
            function2 = function1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new w4w(str, function0, function2, i);
        }
    }

    public static final void e0(Bundle bundle, String str, Bundle bundle2) {
        str.getClass();
        bundle2.getClass();
        bundle.putBundle(str, bundle2);
    }

    public static final void f(dsj dsjVar, o7l o7lVar, float f, va4 va4Var, Function2 function2, Function0 function0, Function0 function1, Function0 function3, rk5 rk5Var, int i, int i2) {
        o7l o7lVar2;
        int i3;
        float f2;
        int i4;
        Function2 function4;
        int i5;
        int i6;
        wce wceVar;
        Function0 function5;
        o7l o7lVar3;
        float f3;
        Function2 function6;
        va4 va4Var2;
        Function0 function7;
        Function0 function8;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1151628116);
        int i7 = (wceVar2.h(dsjVar) ? 4 : 2) | i;
        int i8 = i2 & 2;
        if (i8 != 0) {
            i3 = i7 | 48;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i3 = i7 | (wceVar2.h(o7lVar2) ? 32 : 16);
        }
        int i9 = i2 & 4;
        if (i9 != 0) {
            i4 = i3 | 384;
            f2 = f;
        } else {
            f2 = f;
            i4 = i3 | (wceVar2.e(f2) ? 256 : 128);
        }
        int i10 = i2 & 8;
        if (i10 != 0) {
            i4 |= 3072;
        } else if ((i & 3072) == 0) {
            i4 |= wceVar2.f(va4Var == null ? -1 : va4Var.ordinal()) ? 2048 : 1024;
        }
        int i11 = i2 & 16;
        if (i11 != 0) {
            i5 = i4 | 24576;
            function4 = function2;
        } else {
            function4 = function2;
            i5 = i4 | (wceVar2.j(function4) ? 16384 : 8192);
        }
        int i12 = 196608 | i5;
        int i13 = i2 & 64;
        if (i13 != 0) {
            i6 = i5 | 1769472;
        } else {
            i6 = i12 | (wceVar2.j(function1) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        }
        int i14 = i6 | (wceVar2.j(function3) ? 8388608 : 4194304);
        if (wceVar2.t0(i14 & 1, (4793491 & i14) != 4793490)) {
            o7l o7lVar4 = i8 != 0 ? l7l.b : o7lVar2;
            float f4 = i9 != 0 ? 1.0f : f2;
            va4 va4Var3 = i10 != 0 ? va4.Large : va4Var;
            Function2 function9 = i11 != 0 ? null : function4;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new e3z((byte) 10);
                wceVar2.R0(objO0);
            }
            Function0 function10 = (Function0) objO0;
            if (i13 != 0) {
                Object objO1 = wceVar2.o0();
                if (objO1 == pk5Var) {
                    objO1 = new e3z((byte) 11);
                    wceVar2.R0(objO1);
                }
                function8 = (Function0) objO1;
            } else {
                function8 = function1;
            }
            c6x c6xVar = dsjVar.h;
            String str = dsjVar.b;
            int i15 = i14 >> 6;
            wceVar = wceVar2;
            d(dsjVar.e, new apy(str), new apy(str), dsjVar.g, false, dsjVar.i, (pm9) ut3.d0(c6xVar, wceVar2, 0).getValue(), o7lVar4, false, f4, 0.0f, va4Var3, function9, function10, function8, function3, szr.K(957200915, wceVar2, new x4u(dsjVar, (byte) 15)), wceVar, ((i14 << 18) & 29360128) | ((i14 << 21) & 1879048192), (i15 & SyslogConstants.LOG_ALERT) | 1572864 | (i15 & 896) | 3072 | (57344 & i15) | (i15 & 458752), 1280);
            o7lVar3 = o7lVar4;
            f3 = f4;
            va4Var2 = va4Var3;
            function6 = function9;
            function7 = function10;
            function5 = function8;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            function5 = function1;
            o7lVar3 = o7lVar2;
            f3 = f2;
            function6 = function4;
            va4Var2 = va4Var;
            function7 = function0;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xhz(dsjVar, o7lVar3, f3, va4Var2, function6, function7, function5, function3, i, i2, (byte) 1);
        }
    }

    public static final void f0(String str, String str2, Bundle bundle) {
        str.getClass();
        str2.getClass();
        bundle.putString(str, str2);
    }

    public static final void g(final yho yhoVar, final uor uorVar, final ybb ybbVar, final Function0 function0, final o7l o7lVar, final boolean z, rk5 rk5Var, final int i) {
        int i2;
        final Function0 function1;
        o7l o7lVar2;
        f6s f6sVarE;
        Function2 function2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-396800553);
        int i3 = i & 6;
        fk3 fk3Var = fk3.a;
        if (i3 == 0) {
            i2 = (wceVar.h(fk3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(yhoVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(uorVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(ybbVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            function1 = function0;
            i2 |= wceVar.j(function1) ? 16384 : 8192;
        } else {
            function1 = function0;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar.i(z) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        int i4 = i2;
        if (wceVar.t0(i4 & 1, (599187 & i4) != 599186)) {
            boolean z2 = yhoVar != null;
            boolean z3 = uorVar != null && uorVar.b;
            if (z2 || z3 || z) {
                o7lVar2 = o7lVar;
                o7l o7lVarA = fk3Var.a(o7lVar2, jy9.j);
                x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarA);
                jk5.j0.getClass();
                vuh vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA, ik5.g);
                h7z.f(wceVar, q2qVarP, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF, ik5.d);
                if (z3) {
                    wceVar.F0(-512638580);
                    tor.c(uorVar, function0, null, wceVar, ((i4 >> 6) & 14) | ((i4 >> 9) & SyslogConstants.LOG_ALERT), 4);
                    if (z2) {
                        wceVar.F0(-512448612);
                        zfx.b.getClass();
                        jwo.t(l7l.b, y29.C, wceVar, false);
                    } else {
                        wceVar.F0(-512363083);
                        wceVar.w(false);
                    }
                    wceVar.w(false);
                } else {
                    wceVar.F0(-512353163);
                    wceVar.w(false);
                }
                if (z) {
                    wceVar.F0(-512311065);
                    cac.a(gbc.a(wceVar), new bpy(R.string.accessibility_fall_foliage_week_picker), null, wceVar, 0, 4);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-512113099);
                    wceVar.w(false);
                }
                if (z2) {
                    wceVar.F0(-512076829);
                    w2l.m.V0(((i4 >> 6) & SyslogConstants.LOG_ALERT) | 3072, wceVar, isg.G(yhoVar), null, ybbVar);
                    wceVar = wceVar;
                    wceVar.w(false);
                } else {
                    wceVar.F0(-511905771);
                    wceVar.w(false);
                }
                wceVar.w(true);
            } else {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                }
                final byte b2 = 0;
                function2 = new Function2() { // from class: cbk
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        byte b3 = b2;
                        int i5 = i;
                        switch (b3) {
                            case 0:
                                ((Integer) obj2).getClass();
                                waj.g(yhoVar, uorVar, ybbVar, function1, o7lVar, z, (rk5) obj, p45.i0(i5 | 1));
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                waj.g(yhoVar, uorVar, ybbVar, function1, o7lVar, z, (rk5) obj, p45.i0(i5 | 1));
                                break;
                        }
                        return Unit.a;
                    }
                };
            }
            f6sVarE.d = function2;
        }
        o7lVar2 = o7lVar;
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final byte b3 = 1;
            final o7l o7lVar3 = o7lVar2;
            function2 = new Function2() { // from class: cbk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b4 = b3;
                    int i5 = i;
                    switch (b4) {
                        case 0:
                            ((Integer) obj2).getClass();
                            waj.g(yhoVar, uorVar, ybbVar, function0, o7lVar3, z, (rk5) obj, p45.i0(i5 | 1));
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            waj.g(yhoVar, uorVar, ybbVar, function0, o7lVar3, z, (rk5) obj, p45.i0(i5 | 1));
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }

    public static final void g0(Bundle bundle, String str, List list) {
        str.getClass();
        list.getClass();
        bundle.putStringArrayList(str, mbj.p0(list));
    }

    public static final void h(bpy bpyVar, e9g e9gVar, List list, Function1 function1, Function0 function0, rk5 rk5Var, int i) {
        fx8 fx8Var = fx8.F;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(353597390);
        int i2 = (i & 6) == 0 ? (wceVar.h(bpyVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= wceVar.h(fx8Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? wceVar.h(e9gVar) : wceVar.j(e9gVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? wceVar.h(list) : wceVar.j(list) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.j(function1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar.t0(i2 & 1, (74899 & i2) != 74898)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            boolean z = ((i2 & 57344) == 16384) | ((i2 & 7168) == 2048 || ((i2 & 4096) != 0 && wceVar.h(list)));
            Object objO1 = wceVar.o0();
            if (z || objO1 == pk5Var) {
                List<g1m> list2 = list;
                ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                for (g1m g1mVar : list2) {
                    arrayList.add(new bk6(new bpy(g1mVar.c), null, null, null, new w8g(g1mVar.b), null, null, new gh5(true, 990796677, new f8q(g1mVar, (byte) 9)), new ijd(function1, g1mVar, uhlVar, (byte) 27), 238));
                }
                objO1 = isg.c0(a.c(new dk6(0, isg.c0(arrayList))));
                wceVar.R0(objO1);
            }
            tfg tfgVar = (tfg) objO1;
            int i3 = ok6.a;
            nk6 nk6Var = nk6.a;
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new vyp(uhlVar, (byte) 8);
                wceVar.R0(objO2);
            }
            nk6Var.a(tfgVar, null, null, null, uhlVar, (Function0) objO2, szr.K(-260367106, wceVar, new d5p(bpyVar, e9gVar, function0, uhlVar)), wceVar, 1794048, 14);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s6p(bpyVar, e9gVar, list, function1, function0, i);
        }
    }

    public static final nl20 h0(rk5 rk5Var) {
        ol20 ol20VarA = r7j.a(rk5Var);
        if (ol20VarA == null) {
            k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            return null;
        }
        wce wceVar = (wce) rk5Var;
        Activity activity = (Activity) wceVar.n(s3j.a);
        boolean zJ = wceVar.j(activity);
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (zJ || objO0 == pk5Var) {
            objO0 = new uss(activity, (byte) 4);
            wceVar.R0(objO0);
        }
        Function0 function0 = (Function0) objO0;
        uhl uhlVarN0 = al6.N0(function0, rk5Var);
        wce wceVar2 = (wce) rk5Var;
        boolean zH = wceVar2.h(uhlVarN0) | wceVar2.h(ol20VarA);
        Object objO1 = wceVar2.o0();
        if (zH || objO1 == pk5Var) {
            ll20 viewModelStore = ol20VarA.getViewModelStore();
            objO1 = new nl20(new z320(function0, viewModelStore, (byte) 8), new gh5(true, -1481256515, new x4u(viewModelStore, (byte) 27)));
            wceVar2.R0(objO1);
        }
        return (nl20) objO1;
    }

    public static final void i(t2a t2aVar, n3l n3lVar, rk5 rk5Var, int i, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(63379386);
        int i4 = (wceVar.h(t2aVar) ? 4 : 2) | i;
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 = i4 | 48;
        } else {
            i3 = i4 | (wceVar.h(n3lVar) ? 32 : 16);
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            if (i5 != 0) {
                n3lVar = null;
            }
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), !szr.D(wceVar), null, szr.K(372392048, wceVar, new k4m(t2aVar, n3lVar, (byte) 10)), wceVar, 3072, 4);
        } else {
            wceVar.w0();
        }
        n3l n3lVar2 = n3lVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia4((byte) 12, i, i2, t2aVar, n3lVar2);
        }
    }

    public static final void i0(Bundle bundle, String str) {
        bundle.remove(str);
    }

    public static final void j(File file, boolean z, Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(371254379);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(file) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function1) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), true, null, szr.K(654962337, wceVar, new bj(file, function1, z, function0)), wceVar, 3120, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ae1((Object) file, z, (Object) function0, (Object) function1, i, (byte) 15);
        }
    }

    public static final void j0(int i, int i2, emv emvVar) {
        emvVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = (~i) & i2;
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(emvVar.f(i4));
            }
            i3 >>>= 1;
        }
        String strI = emvVar.i();
        strI.getClass();
        throw new MissingFieldException(arrayList.size() == 1 ? rr4.r(new StringBuilder("Field '"), (String) arrayList.get(0), "' is required for type with serial name '", strI, "', but it was missing") : "Fields " + arrayList + " are required for type with serial name '" + strI + "', but they were missing", strI, null, arrayList);
    }

    public static final void k(efo efoVar, List list, Function1 function1, Function1 function2, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(365326730);
        int i2 = i | (wceVar.h(efoVar) ? 4 : 2) | (wceVar.h(list) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            bpy bpyVar = efoVar.a;
            e9g e9gVar = efoVar.b;
            boolean z = (i2 & 7168) == 2048;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new hxn(function2, (byte) 28);
                wceVar.R0(objO0);
            }
            h(bpyVar, e9gVar, list, function1, (Function0) objO0, wceVar, (i2 << 6) & 64512);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d5p((Object) efoVar, (Object) list, (Object) function1, (Object) function2, i, (byte) 24);
        }
    }

    public static ba00 k0(r900 r900Var, String str, Long l) {
        r900Var.getClass();
        if (r900Var == r900.ContentGuide && str != null) {
            return new v900(l, str);
        }
        if (!w52.a0(new r900[]{r900.ContentCurated, r900.ContentProgrammatic}).contains(r900Var)) {
            if (r900Var == r900.InfoLowCellService) {
                return w900.a;
            }
            if (r900Var == r900.InfoPermitRequired) {
                return x900.a;
            }
            if (r900Var.isReview()) {
                return y900.a;
            }
        }
        return u900.a;
    }

    public static final void l(ycp ycpVar, Function0 function0, rk5 rk5Var, int i) {
        ycpVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-48509782);
        int i2 = i | (wceVar.h(ycpVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            e3o e3oVar = e3o.u;
            iwy iwyVar = iwy.a;
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new ux00((byte) 7);
                wceVar.R0(objO0);
            }
            e3oVar.e(iwyVar, function0, o7lVarE, null, (Function0) objO0, null, null, null, false, null, szr.K(1327766551, wceVar, new x4u(ycpVar, (byte) 25)), wceVar, (i2 & SyslogConstants.LOG_ALERT) | 24966, 1000);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kjy(ycpVar, function0, i, (byte) 16);
        }
    }

    public static x8g l0(r900 r900Var) {
        cx8 cx8Var = cx8.l;
        r900Var.getClass();
        switch (ea00.a[r900Var.ordinal()]) {
            case 1:
            case 2:
            case 3:
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                return cx8Var;
            case 4:
                zfx.a.getClass();
                mx8 mx8Var2 = mx8.a;
                return cx8.B;
            case 5:
                zfx.a.getClass();
                mx8 mx8Var3 = mx8.a;
                return cx8.m;
            case 6:
                zfx.a.getClass();
                mx8 mx8Var4 = mx8.a;
                return ax8.H;
            case 7:
                zfx.a.getClass();
                mx8 mx8Var5 = mx8.a;
                return cx8.f;
            case 8:
                zfx.a.getClass();
                mx8 mx8Var6 = mx8.a;
                return cx8.H;
            case 9:
                zfx.a.getClass();
                mx8 mx8Var7 = mx8.a;
                return cx8.k;
            case 10:
                zfx.a.getClass();
                mx8 mx8Var8 = mx8.a;
                return cx8.C;
            case 11:
                zfx.a.getClass();
                mx8 mx8Var9 = mx8.a;
                return cx8.t;
            case 12:
                zfx.a.getClass();
                mx8 mx8Var10 = mx8.a;
                return cx8.u;
            case 13:
                zfx.a.getClass();
                mx8 mx8Var11 = mx8.a;
                return cx8.r;
            case 14:
                zfx.a.getClass();
                mx8 mx8Var12 = mx8.a;
                return ax8.I;
            case 15:
                zfx.a.getClass();
                mx8 mx8Var13 = mx8.a;
                return cx8.z;
            case 16:
                zfx.a.getClass();
                mx8 mx8Var14 = mx8.a;
                return cx8.j;
            case 17:
                zfx.a.getClass();
                mx8 mx8Var15 = mx8.a;
                return cx8.h;
            case 18:
                zfx.a.getClass();
                mx8 mx8Var16 = mx8.a;
                return cx8.n;
            case 19:
                zfx.a.getClass();
                mx8 mx8Var17 = mx8.a;
                return cx8.w;
            case 20:
                zfx.a.getClass();
                mx8 mx8Var18 = mx8.a;
                return cx8.x;
            case 21:
                zfx.a.getClass();
                mx8 mx8Var19 = mx8.a;
                return cx8.D;
            case 22:
                zfx.a.getClass();
                mx8 mx8Var20 = mx8.a;
                return cx8.A;
            case 23:
                zfx.a.getClass();
                mx8 mx8Var21 = mx8.a;
                return cx8.y;
            case 24:
                zfx.a.getClass();
                mx8 mx8Var22 = mx8.a;
                return cx8.o;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                zfx.a.getClass();
                mx8 mx8Var23 = mx8.a;
                return cx8.s;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                zfx.a.getClass();
                mx8 mx8Var24 = mx8.a;
                return cx8.q;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                zfx.a.getClass();
                mx8 mx8Var25 = mx8.a;
                return hx8.f;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                zfx.a.getClass();
                mx8 mx8Var26 = mx8.a;
                return cx8Var;
            default:
                k530.a();
                return null;
        }
    }

    public static final void m(hkp hkpVar, o7l o7lVar, rk5 rk5Var, int i) {
        hkpVar.getClass();
        tfg tfgVar = hkpVar.a;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1339285279);
        int i2 = (wceVar.h(hkpVar) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            String str = hkpVar.b;
            boolean zIsEmpty = tfgVar.b.isEmpty();
            if (zIsEmpty) {
                wceVar.F0(-583274357);
                wceVar.w(false);
            } else {
                wceVar.F0(-583325290);
                mbj.o(tfgVar, null, wceVar, 0);
                wceVar.w(false);
            }
            if (str.length() > 0) {
                wceVar.F0(-583198593);
                zfx.b.getClass();
                float f = y29.G;
                u2j.h(0, wceVar, ut3.I0(l7l.b, f, zIsEmpty ? 32.0f : 0.0f, f, !zIsEmpty ? y29.I : 32.0f), str);
                wceVar.w(false);
            } else {
                wceVar.F0(-582808117);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new clo(hkpVar, o7lVar, i, (byte) 6);
        }
    }

    public static final alo m0(List list) {
        Object objPrevious;
        list.getClass();
        ArrayList arrayListO0 = o0(list);
        Iterator it = new ykk(list).iterator();
        do {
            ListIterator listIterator = ((eet) it).b;
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (Z((mko) objPrevious) == null);
        mko mkoVar = (mko) objPrevious;
        return new alo(arrayListO0, mkoVar != null ? Integer.valueOf(gmk.a(mkoVar.b * 100.0d)) : null);
    }

    public static final void n(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(111329000);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(o7lVarE, y29.G, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            mbj.p(null, wceVar, 0);
            u2j.i(ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, 48.0f, 7), wceVar, 6);
            wceVar.w(true);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s3n(o7lVar, i, (byte) 12);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v9, types: [int] */
    /* JADX WARN: Type inference failed for: r6v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v8 */
    public static final izp n0(ld00 ld00Var, xw00 xw00Var, m0q m0qVar, List list) {
        int i;
        Object next;
        ayp aypVar;
        Iterable iterableR;
        ?? r6;
        boolean z;
        d1q d1qVar;
        Iterator it;
        String str;
        kzp kzpVar;
        ChronoZonedDateTime<LocalDate> chronoZonedDateTimeWithZoneSameInstant;
        ld00Var.getClass();
        xw00Var.getClass();
        m0qVar.getClass();
        boolean z2 = ld00Var instanceof jd00;
        izp gzpVar = hzp.a;
        if (!z2) {
            if (ld00Var.equals(kd00.a)) {
                return gzpVar;
            }
            k530.a();
            return null;
        }
        if (list == null) {
            return fzp.a;
        }
        fd00 fd00VarA = fd00.a(((jd00) ld00Var).a, list);
        ZonedDateTime zonedDateTimeNow = ZonedDateTime.now();
        zonedDateTimeNow.getClass();
        wzp wzpVar = fd00VarA.i;
        List list2 = fd00VarA.m;
        ArrayList arrayListV = w52.v(new String[]{wzpVar != null ? wzpVar.a : null, wzpVar != null ? wzpVar.b : null});
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListV) {
            if (!StringsKt.T((String) obj)) {
                arrayList.add(obj);
            }
        }
        String strB0 = CollectionsKt.b0(arrayList, "\n\n", null, null, null, 62);
        String str2 = !StringsKt.T(strB0) ? strB0 : null;
        List list3 = list2;
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list3.iterator();
        while (true) {
            i = 1;
            if (!it2.hasNext()) {
                break;
            }
            vxp vxpVar = (vxp) it2.next();
            ZoneId zoneId = fd00VarA.g;
            ZonedDateTime zonedDateTime = vxpVar.b;
            if (zonedDateTime == null) {
                kzpVar = null;
            } else {
                LocalDate localDate = vxpVar.a;
                if (zoneId != null && (chronoZonedDateTimeWithZoneSameInstant = zonedDateTime.withZoneSameInstant(zoneId)) != null) {
                    zonedDateTime = chronoZonedDateTimeWithZoneSameInstant;
                }
                kzpVar = new kzp(localDate, zonedDateTime, zoneId != null);
            }
            if (kzpVar != null) {
                arrayList2.add(kzpVar);
            }
        }
        p0q o0qVar = n0q.a;
        if (str2 == null && arrayList2.isEmpty()) {
            z = true;
            r6 = 0;
        } else {
            String str3 = fd00VarA.b;
            if (str3 == null || StringsKt.T(str3)) {
                str3 = null;
            }
            Iterator it3 = CollectionsKt.B0(list3, new y0o((byte) 3)).iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
                vxp vxpVar2 = (vxp) next;
                ZonedDateTime zonedDateTime2 = vxpVar2.b;
                ZonedDateTime zonedDateTime3 = vxpVar2.c;
                if (zonedDateTime2 != null && zonedDateTime3 != null && !zonedDateTimeNow.isBefore(zonedDateTime2) && !zonedDateTimeNow.isAfter(zonedDateTime3)) {
                    break;
                }
            }
            vxp vxpVar3 = (vxp) next;
            if (vxpVar3 != null) {
                LocalDate localDate2 = vxpVar3.a;
                String str4 = vxpVar3.h;
                if (str4 == null || StringsKt.T(str4)) {
                    str4 = null;
                }
                aypVar = new ayp(localDate2, str4);
            } else {
                aypVar = null;
            }
            tfg tfgVarC0 = isg.c0(arrayList2);
            Locale locale = Locale.getDefault();
            locale.getClass();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list3) {
                vxp vxpVar4 = (vxp) obj2;
                ZonedDateTime zonedDateTime4 = vxpVar4.b;
                if (zonedDateTime4 != null && zonedDateTime4.isAfter(zonedDateTimeNow) && !vxpVar4.a.isBefore(zonedDateTimeNow.toLocalDate())) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                arrayList4.add(((vxp) it4.next()).a);
            }
            Set setQ0 = CollectionsKt.Q0(arrayList4);
            DayOfWeek firstDayOfWeek = WeekFields.of(locale).getFirstDayOfWeek();
            if (setQ0.isEmpty()) {
                iterableR = y9a.b;
            } else {
                Set set = setQ0;
                iterableR = zlv.r(zlv.q(vlv.e(YearMonth.from((TemporalAccessor) CollectionsKt.n0(set)), new c4p((byte) 28)), new egn((Object) YearMonth.from((TemporalAccessor) CollectionsKt.j0(set)), (byte) 17)));
            }
            Iterable iterable = iterableR;
            ArrayList arrayList5 = new ArrayList(jz4.q(10, iterable));
            Iterator it5 = iterable.iterator();
            while (it5.hasNext()) {
                YearMonth yearMonth = (YearMonth) it5.next();
                firstDayOfWeek.getClass();
                vei veiVarB = a.b();
                int iFloorMod = Math.floorMod(yearMonth.atDay(i).getDayOfWeek().getValue() - firstDayOfWeek.getValue(), 7);
                int i2 = 0;
                while (true) {
                    d1qVar = d1q.a;
                    if (i2 >= iFloorMod) {
                        break;
                    }
                    veiVarB.add(d1qVar);
                    i2++;
                }
                int iLengthOfMonth = yearMonth.lengthOfMonth();
                int i3 = 1;
                String str5 = str3;
                if (1 <= iLengthOfMonth) {
                    while (true) {
                        it = it5;
                        LocalDate localDateAtDay = yearMonth.atDay(i3);
                        localDateAtDay.getClass();
                        str = str2;
                        veiVarB.add(new e1q(localDateAtDay, setQ0.contains(yearMonth.atDay(i3))));
                        if (i3 == iLengthOfMonth) {
                            break;
                        }
                        i3++;
                        it5 = it;
                        str2 = str;
                    }
                } else {
                    it = it5;
                    str = str2;
                }
                while (veiVarB.d() < 42) {
                    veiVarB.add(d1qVar);
                }
                arrayList5.add(new j1q(yearMonth, isg.c0(a.a(veiVarB))));
                str3 = str5;
                it5 = it;
                str2 = str;
                i = 1;
            }
            String str6 = str3;
            tfg tfgVarC1 = isg.c0(arrayList5);
            firstDayOfWeek.getClass();
            r6 = 0;
            z = true;
            gzpVar = new gzp(str2, str6, aypVar, tfgVarC0, new k1q(tfgVarC1, 0, null, firstDayOfWeek), o0qVar, false);
        }
        gzp gzpVar2 = gzpVar instanceof gzp ? (gzp) gzpVar : null;
        if (gzpVar2 != null) {
            k1q k1qVar = gzpVar2.e;
            tfg tfgVar = k1qVar.a;
            LocalDate localDateC = xw00Var.c();
            int iB = xw00Var.b();
            int size = tfgVar.size() - 1;
            ?? r11 = size;
            if (size < 0) {
                r11 = r6;
            }
            gzpVar = gzp.a(gzpVar2, new k1q(tfgVar, ixr.d(iB, r6, r11), localDateC, k1qVar.d), null, r6, 111);
        }
        gzp gzpVar3 = gzpVar instanceof gzp ? (gzp) gzpVar : null;
        if (gzpVar3 == null) {
            return gzpVar;
        }
        List<g0q> list4 = fd00VarA.n;
        ArrayList arrayList6 = new ArrayList(jz4.q(10, list4));
        for (g0q g0qVar : list4) {
            LocalDate localDate3 = g0qVar.b;
            f0q f0qVar = new f0q(g0qVar.a);
            if (m0qVar.e().contains(localDate3) || localDate3.equals(m0qVar.a())) {
                f0qVar = null;
            }
            arrayList6.add(m0qVar.g(fd00VarA, localDate3, f0qVar));
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it6 = list4.iterator();
        while (it6.hasNext()) {
            linkedHashSet.add(((g0q) it6.next()).b);
        }
        List listM0 = CollectionsKt.M0(CollectionsKt.P0(CollectionsKt.s0(CollectionsKt.s0(w52.v(new LocalDate[]{m0qVar.c(), m0qVar.a()}), m0qVar.e()), m0qVar.b())));
        ArrayList arrayList7 = new ArrayList();
        for (Object obj3 : listM0) {
            if (!linkedHashSet.contains((LocalDate) obj3)) {
                arrayList7.add(obj3);
            }
        }
        ArrayList arrayList8 = new ArrayList(jz4.q(10, arrayList7));
        Iterator it7 = arrayList7.iterator();
        while (it7.hasNext()) {
            arrayList8.add(m0qVar.g(fd00VarA, (LocalDate) it7.next(), null));
        }
        List listB0 = CollectionsKt.B0(CollectionsKt.s0(arrayList6, arrayList8), new y0o((byte) 4));
        if (listB0.isEmpty()) {
            listB0 = null;
        }
        if (listB0 != null) {
            o0qVar = new o0q(isg.c0(listB0));
        }
        return gzp.a(gzpVar3, null, o0qVar, m0qVar.a() != null ? z : r6, 31);
    }

    public static final void o(wxq wxqVar, Function1 function1, Function0 function0, Function1 function2, Function1 function3, rk5 rk5Var, int i) {
        int i2;
        Function1 function4;
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1855777581);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(wxqVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            function4 = function3;
            i2 |= wceVar.j(function4) ? 16384 : 8192;
        } else {
            function4 = function3;
        }
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            zfx.b.getClass();
            float f = y29.E;
            tfg tfgVar = wxqVar.a;
            vxq vxqVar = wxqVar.c;
            efo efoVar = wxqVar.d;
            o7l o7lVarH0 = ut3.H0(phw.e(l7l.b, 1.0f), f, 0.0f, 2);
            boolean zE = ((i2 & 14) == 4) | wceVar.e(f) | wceVar.h(efoVar) | ((57344 & i2) == 16384) | ((i2 & 7168) == 2048) | wceVar.h(tfgVar) | ((i2 & SyslogConstants.LOG_ALERT) == 32) | ((i2 & 896) == 256) | wceVar.j(vxqVar);
            Object objO0 = wceVar.o0();
            if (zE || objO0 == qk5.a) {
                i3 = 0;
                oxq oxqVar = new oxq(f, tfgVar, vxqVar, efoVar, wxqVar, function4, function2, function1, function0);
                wceVar.R0(oxqVar);
                objO0 = oxqVar;
            } else {
                i3 = 0;
            }
            jq6.k(o7lVarH0, (Function2) objO0, wceVar, i3, i3);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s6p((Object) wxqVar, (Object) function1, (Object) function0, (Object) function2, (Object) function3, i, (byte) 6);
        }
    }

    public static final ArrayList o0(List list) {
        list.getClass();
        ykk ykkVar = new ykk(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = ykkVar.iterator();
        while (true) {
            ListIterator listIterator = ((eet) it).b;
            if (!listIterator.hasPrevious()) {
                return arrayList;
            }
            qlo qloVarZ = Z((mko) listIterator.previous());
            if (qloVarZ != null) {
                arrayList.add(qloVarZ);
            }
        }
    }

    public static final void p(vxq vxqVar, Function0 function0, Function1 function1, Function1 function2, boolean z, wce wceVar, int i) {
        if (vxqVar != null) {
            if (vxqVar instanceof txq) {
                wceVar.F0(1481975230);
                dl5.l(((txq) vxqVar).a, function0, null, z, wceVar, (i << 9) & 7168, 4);
                wceVar.w(false);
                return;
            } else if (vxqVar instanceof uxq) {
                wceVar.F0(1482276519);
                uxq uxqVar = (uxq) vxqVar;
                t(uxqVar, z ? null : uxqVar.d, function1, function0, function2, wceVar, 0);
                wceVar.w(false);
                return;
            }
        }
        throw yjx.p(wceVar, -506386010, false);
    }

    public static void p0(us5 us5Var, String str, String str2) {
        us5Var.getClass();
        str2.getClass();
    }

    public static final void q(a5w a5wVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1983809585);
        int i2 = i | (wceVar.h(a5wVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            o7l o7lVarH0 = ut3.H0(phw.e(o7lVar, 1.0f), 0.0f, 8.0f, 1);
            idu iduVarA = hdu.a(new j42(8.0f, true, new b31((byte) 25)), jy9.m, wceVar, 54);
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
            uvh uvhVar = new uvh(1.0f, true);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, uvhVar);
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
            vlf vlfVar = vlf.u;
            vlfVar.J(new apy(d6e.B("key=\"", a5wVar.a, "\"")), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 1022);
            zfx.b.getClass();
            e78.d(wceVar, phw.n(l7l.b, y29.A));
            vlfVar.I(new apy(d6e.B("value=\"", a5wVar.b, "\"")), null, null, o29.d, null, 0, 0, null, null, null, wceVar, 0, 0, 1014);
            wceVar.w(true);
            vlf vlfVar2 = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            vlfVar2.r(gx8.p, "Clear ".concat(a5wVar.a), null, null, false, null, null, null, function0, wceVar, ((i2 << 21) & 234881024) | 384, 248);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zmu((Object) a5wVar, (Object) function0, (Object) o7lVar, i, (byte) 12);
        }
    }

    public static android.util.Pair q0(RandomAccessFile randomAccessFile, int i) throws IOException {
        int i2;
        long length = randomAccessFile.length();
        if (length < 22) {
            return null;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(((int) Math.min(i, (-22) + length)) + 22);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        long jCapacity = length - ((long) byteBufferAllocate.capacity());
        randomAccessFile.seek(jCapacity);
        randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
        r0(byteBufferAllocate);
        int iCapacity = byteBufferAllocate.capacity();
        if (iCapacity >= 22) {
            int i3 = iCapacity - 22;
            int iMin = Math.min(i3, 65535);
            int i4 = 0;
            while (true) {
                if (i4 >= iMin) {
                    i2 = -1;
                    break;
                }
                i2 = i3 - i4;
                if (byteBufferAllocate.getInt(i2) == 101010256 && ((char) byteBufferAllocate.getShort(i2 + 20)) == i4) {
                    break;
                }
                i4++;
            }
        } else {
            i2 = -1;
            break;
        }
        if (i2 == -1) {
            return null;
        }
        byteBufferAllocate.position(i2);
        ByteBuffer byteBufferSlice = byteBufferAllocate.slice();
        byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
        return android.util.Pair.create(byteBufferSlice, Long.valueOf(jCapacity + ((long) i2)));
    }

    public static final void r(boolean z, String str, boolean z2, int i, ylt yltVar, Function0 function0, Function0 function1, Function0 function2, Function0 function3, rk5 rk5Var, int i2) {
        wce wceVar;
        boolean z3;
        l7l l7lVar;
        boolean z4;
        str.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(2104061604);
        int i3 = i2 | (wceVar2.i(z) ? 4 : 2) | (wceVar2.h(str) ? 32 : 16) | (wceVar2.i(z2) ? 256 : 128) | (wceVar2.f(i) ? 2048 : 1024) | (wceVar2.h(yltVar) ? 16384 : 8192) | (wceVar2.j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.j(function1) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.j(function2) ? 8388608 : 4194304) | (wceVar2.j(function3) ? 67108864 : 33554432);
        if (!wceVar2.t0(i3 & 1, (38347923 & i3) != 38347922)) {
            wceVar = wceVar2;
            wceVar.w0();
        } else if (yltVar != null || z || z2) {
            wceVar2.F0(1347029328);
            float f = y29.E;
            l7l l7lVar2 = l7l.b;
            o7l o7lVarE = phw.e(ut3.J0(l7lVar2, 0.0f, f, 0.0f, 0.0f, 13), 1.0f);
            ja3 ja3Var = jy9.m;
            idu iduVarA = hdu.a(al6.h, ja3Var, wceVar2, 54);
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
            h7z.f(wceVar2, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var4);
            idu iduVarA2 = hdu.a(new j42(y29.C, true, new b31((byte) 25)), ja3Var, wceVar2, 48);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, l7lVar2);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA2, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var4);
            if (yltVar == null) {
                wceVar2.F0(1351654271);
                z3 = false;
                wceVar2.w(false);
                l7lVar = l7lVar2;
                wceVar = wceVar2;
                z4 = true;
            } else {
                z3 = false;
                wceVar2.F0(1351654272);
                coj.k(yltVar, yltVar.b ? function3 : function2, wceVar2, 0);
                if (z) {
                    wceVar2.F0(-242371090);
                    l7lVar = l7lVar2;
                    z4 = true;
                    vlf.u.I(new bpy(R.string.list_item_separator_dot), null, null, null, null, 0, 0, null, null, null, wceVar2, 0, 0, 1022);
                    wceVar = wceVar2;
                    wceVar.w(false);
                } else {
                    l7lVar = l7lVar2;
                    wceVar = wceVar2;
                    z4 = true;
                    wceVar.F0(-242247121);
                    wceVar.w(false);
                }
                Unit unit = Unit.a;
                wceVar.w(false);
            }
            if (z) {
                wceVar.F0(1352223618);
                egc.p.t(new apy(str), null, null, null, function0, 0, 0, wceVar, (i3 >> 3) & 57344, 110);
                wceVar.w(z3);
            } else {
                wceVar.F0(1352432155);
                wceVar.w(z3);
            }
            wceVar.w(z4);
            if (z2) {
                wceVar.F0(1781034551);
                wce wceVar3 = wceVar;
                ofj.p.g(new l8g(i), "Toggle translation", b.c(l7lVar, false, null, null, function1, 15), null, null, wceVar3, 48, 24);
                wceVar = wceVar3;
                wceVar.w(z3);
            } else {
                wceVar.F0(1781271391);
                wceVar.w(z3);
            }
            wceVar.w(z4);
            wceVar.w(z3);
        } else {
            wceVar2.F0(1348586334);
            wceVar2.w(false);
            wceVar = wceVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new i9(z, str, z2, i, yltVar, function0, function1, function2, function3, i2);
        }
    }

    public static void r0(ByteBuffer byteBuffer) {
        if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
            return;
        }
        k530.l("ByteBuffer byte order must be little endian");
    }

    public static final void s(sxq sxqVar, Function1 function1, Function0 function0, Function1 function2, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1054822536);
        int i2 = i | (wceVar.h(sxqVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            boolean z = ((i2 & 14) == 4) | ((i2 & SyslogConstants.LOG_ALERT) == 32) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                f32 f32Var = new f32(sxqVar, function1, function0, function2, (byte) 26);
                wceVar.R0(f32Var);
                objO0 = f32Var;
            }
            Function0 function3 = (Function0) objO0;
            if (sxqVar != null) {
                if (sxqVar instanceof qxq) {
                    wceVar.F0(2058100050);
                    qxq qxqVar = (qxq) sxqVar;
                    boolean z2 = qxqVar.a.f;
                    bti.f(qxqVar.b, null, null, z2, function3, szr.K(1577982835, wceVar, new ah8(sxqVar, z2)), wceVar, 196608, 6);
                    wceVar.w(false);
                } else if (sxqVar instanceof rxq) {
                    wceVar.F0(2058748942);
                    rxq rxqVar = (rxq) sxqVar;
                    bti.g(rxqVar.a, null, rxqVar.c, c9g.b, null, function3, wceVar, 3072, 18);
                    wceVar.w(false);
                }
            }
            throw yjx.p(wceVar, -72159320, false);
        }
        wceVar.w0();
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d5p((Object) sxqVar, (Object) function1, function0, (Object) function2, i, (byte) 23);
        }
    }

    public static final void t(uxq uxqVar, x8g x8gVar, Function1 function1, Function0 function0, Function1 function2, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1253309830);
        int i2 = (wceVar.j(function2) ? 16384 : 8192) | i | (wceVar.h(uxqVar) ? 4 : 2) | (wceVar.h(x8gVar) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.j(function0) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            wceVar.y0();
            if ((i & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
            }
            wceVar.x();
            cpy cpyVar = uxqVar.a;
            boolean z = ((i2 & 14) == 4) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048) | ((i2 & 57344) == 16384);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                f32 f32Var = new f32(uxqVar, function1, function0, function2, (byte) 27);
                wceVar.R0(f32Var);
                objO0 = f32Var;
            }
            zvz.d(cpyVar, (Function0) objO0, uxqVar.c, null, x8gVar, uxqVar.e, false, false, null, wceVar, (i2 << 9) & 57344, 456);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bli(uxqVar, x8gVar, function1, function0, function2, i, (byte) 16);
        }
    }

    public static final void u(br7 br7Var, rk5 rk5Var, int i) {
        br7Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2050477062);
        int i2 = (wceVar.h(br7Var) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            vie vieVar = br7Var.c;
            if (vieVar == null) {
                wceVar.F0(1557877635);
                wceVar.w(false);
            } else {
                wceVar.F0(1557877636);
                e0t e0tVar = e0t.d;
                Object objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    x6d x6dVar = new x6d("icon_map_track_route_elevation", R.drawable.icon_map_track_location, s7g.CENTER, null, null, null, 504);
                    wceVar.R0(x6dVar);
                    objO0 = x6dVar;
                }
                e0tVar.y(vieVar, (x6d) objO0, wceVar, 0);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new f8q(br7Var, i, (byte) 29);
        }
    }

    public static final void v(b5w b5wVar, Function1 function1, Function1 function2, rk5 rk5Var, int i) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-159040608);
        int i2 = i | (wceVar2.h(b5wVar) ? 4 : 2) | (wceVar2.j(function1) ? 32 : 16) | (wceVar2.j(function2) ? 256 : 128);
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = androidx.compose.runtime.b.d(null, vlf.t);
                wceVar2.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            chg.y.C(new apy("SharedPrefs Toolbox"), null, 0.0f, 0.0f, null, null, false, null, szr.K(-1563307453, wceVar2, new ggm(b5wVar, function1, uhlVar, (byte) 25)), wceVar2, 907542528, 190);
            wceVar = wceVar2;
            String str = (String) uhlVar.getValue();
            if (str == null) {
                wceVar.F0(-628614455);
                wceVar.w(false);
            } else {
                wceVar.F0(-628614454);
                boolean zH = wceVar.h(str) | ((i2 & 896) == 256);
                Object objO1 = wceVar.o0();
                if (zH || objO1 == pk5Var) {
                    objO1 = new wrr(function2, str, uhlVar, (byte) 16);
                    wceVar.R0(objO1);
                }
                Function0 function0 = (Function0) objO1;
                Object objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new kmt(uhlVar, (byte) 15);
                    wceVar.R0(objO2);
                }
                e(str, function0, (Function0) objO2, wceVar, 384);
                wceVar.w(false);
            }
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zmu((byte) 11, i, (Object) b5wVar, (Object) function2, function1);
        }
    }

    public static final bdx w(u8h u8hVar, String str) {
        u8hVar.getClass();
        str.getClass();
        return new bdx(str, u8hVar.a);
    }

    public static final void x(Function0 function0, vd9 vd9Var, boolean z, gh5 gh5Var, rk5 rk5Var, int i, int i2) {
        int i3;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1288502147);
        byte b2 = 2;
        if ((i & 6) == 0) {
            i3 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.h(vd9Var) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= wceVar.i(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar.j(gh5Var) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            if (i4 != 0) {
                z = true;
            }
            dl5.j(function0, vd9Var, szr.K(-374489638, wceVar, new ne7(z, gh5Var, b2)), wceVar, (i3 & 14) | 384 | (i3 & SyslogConstants.LOG_ALERT), 0);
        } else {
            wceVar.w0();
        }
        boolean z2 = z;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gk3((Object) function0, (Object) vd9Var, z2, (Object) gh5Var, i, i2, (byte) 8);
        }
    }

    public static final void y(boolean z, o7l o7lVar, float f, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(22561086);
        if ((i & 6) == 0) {
            i2 = (wceVar.i(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.e(f) ? 256 : 128;
        }
        if (!wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            wceVar.w0();
        } else if (!z || f <= 0.0f) {
            wceVar.F0(2103112228);
            wceVar.w(false);
        } else {
            wceVar.F0(2102617127);
            ofj ofjVar = ofj.p;
            o7l o7lVarK = a930.k(o7lVar, f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarK, py8.d.d(wceVar), pwt.a);
            mx8 mx8Var2 = mx8.a;
            ofjVar.o(ax8.B, cy3.h(R.string.trail_completion_completed, 0, wceVar), o7lVarN, m8g.ExtraSmall, l29.d, wceVar, 3072, 0);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new axn(z, o7lVar, f, i);
        }
    }

    public static final void z(pm9 pm9Var, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-343748656);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(pm9Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            zfx.b.getClass();
            o7l o7lVarN = phw.n(o7lVar, y29.G);
            mok mokVarC = rj3.c(jy9.c, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            yg8.f(pm9Var, py8.d, a8g.SMALL, function0, null, false, wceVar, (i2 & 14) | 384 | ((i2 << 6) & 7168), 48);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new let((byte) 26, i, o7lVar, (Object) pm9Var, (Object) function0);
        }
    }
}
