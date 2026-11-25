package defpackage;

import com.alltrails.alltrails.R;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.time.format.DateTimeParseException;
import java.util.GregorianCalendar;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rwi extends rjl {
    public final pcz g;
    public final gvi h;
    public final ofy i;
    public final pui j;
    public final hz0 k;
    public final kpe l;
    public jri m;
    public final m4w n;
    public final m4w o;

    public rwi(pcz pczVar, gvi gviVar, ofy ofyVar, pui puiVar, hz0 hz0Var, kpe kpeVar) {
        pczVar.getClass();
        gviVar.getClass();
        ofyVar.getClass();
        hz0Var.getClass();
        kpeVar.getClass();
        this.g = pczVar;
        this.h = gviVar;
        this.i = ofyVar;
        this.j = puiVar;
        this.k = hz0Var;
        this.l = kpeVar;
        byte b = 0;
        Continuation continuation = null;
        byte b2 = 7;
        m4w m4wVarC = cn1.c(0, 0, null, 7);
        this.n = m4wVarC;
        this.o = m4wVarC;
        B6(qvi.b);
        hz0Var.b(new kwi(pczVar.W.isRecording() ? cd0.ActiveRecording : cd0.BeforeRecording));
        ln1.f0(a930.G(this), null, null, new qwi(this, continuation, b), 3);
        ln1.f0(a930.G(this), null, null, new lki(this, continuation, b2), 3);
    }

    @Override // defpackage.rjl
    public final s63 D6() {
        i1r i1rVarZ;
        boolean z = (511 & 8) == 0;
        if ((511 & 256) != 0) {
            zee zeeVar = zee.b;
            i1rVarZ = chj.Z(zee.c);
        } else {
            i1rVarZ = null;
        }
        return new mwi(true, null, null, z, null, null, false, false, i1rVarZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.rjl
    public final void F6(v13 v13Var) {
        String strH;
        v13Var.getClass();
        boolean z = v13Var instanceof qvi;
        byte b = 1;
        pcz pczVar = this.g;
        hsi wriVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (z) {
            uq50.O(new ced(this.h.g(), new tzf((Object) this, (Continuation) (objArr3 == true ? 1 : 0), (byte) 18), (byte) 2), a930.G(this));
        } else if (v13Var instanceof rvi) {
            this.m = ((rvi) v13Var).b;
        } else if (v13Var instanceof zvi) {
            jri jriVar = this.m;
            if (jriVar != null && (strH = jriVar.h()) != null) {
                H6(new pwi(strH, pczVar.W.isRecording()));
            }
        } else if ((v13Var instanceof ewi) || v13Var.equals(fwi.b)) {
            H6(owi.a);
        } else if (v13Var instanceof gwi) {
            if (this.m != null) {
                I6();
            }
        } else if (v13Var instanceof yvi) {
            this.m = ((yvi) v13Var).b;
        } else if (!(v13Var instanceof hwi)) {
            byte b2 = 3;
            if (v13Var instanceof dwi) {
                if (!((mwi) E6().getValue()).h) {
                    ln1.f0(a930.G(this), null, null, new tqg(this, objArr2 == true ? 1 : 0, b2), 3);
                }
            } else if (v13Var instanceof vvi) {
                ln1.f0(a930.G(this), null, null, new qwi(this, objArr == true ? 1 : 0, b), 3);
            }
        } else if (this.m != null) {
            I6();
        }
        if (v13Var instanceof fc0) {
            fc0 fc0Var = (fc0) v13Var;
            if ((fc0Var instanceof hwi) || (fc0Var instanceof gwi)) {
                wriVar = new esi(tz6.EndTimeUpdate);
            } else if (fc0Var instanceof ewi) {
                wriVar = new esi(tz6.Exit);
            } else if (fc0Var instanceof bwi) {
                wriVar = new esi(tz6.TurnOff);
            } else if (fc0Var instanceof dwi) {
                wriVar = new fsi(true);
            } else if (fc0Var instanceof awi) {
                wriVar = new fsi(false);
            } else if (fc0Var instanceof tvi) {
                wriVar = new wri(kua.TurnOffFailed);
            } else if ((fc0Var instanceof xvi) || fc0Var.equals(pvi.b)) {
                wriVar = new wri(kua.EndTimeUpdateFailed);
            } else if (fc0Var instanceof zvi) {
                wriVar = new esi(tz6.ShareLink);
            } else if (fc0Var instanceof wvi) {
                wriVar = new csi(pczVar.W.isRecording());
            } else {
                tfj.k(this.i.a(), "LiveShareSettingsViewModel", "Unhandled analytics event", null, null, null, 28);
            }
            if (wriVar != null) {
                isi.S(this.k, wriVar);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003a  */
    /* JADX WARN: Code duplicated, block: B:62:0x010e  */
    /* JADX WARN: Code duplicated, block: B:65:0x011c  */
    /* JADX WARN: Code duplicated, block: B:66:0x011e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0122  */
    /* JADX WARN: Code duplicated, block: B:78:0x0135  */
    /* JADX WARN: Code duplicated, block: B:79:0x0137  */
    @Override // defpackage.rjl
    public final s63 G6(v13 v13Var, s63 s63Var) {
        boolean z;
        String strD;
        String str;
        boolean z2;
        Integer numValueOf;
        Integer num;
        boolean z3;
        boolean z4;
        mwi mwiVar = (mwi) s63Var;
        v13Var.getClass();
        mwiVar.getClass();
        boolean z5 = false;
        if (v13Var instanceof zvi) {
            z = false;
        } else {
            z = v13Var instanceof cwi ? true : mwiVar.a;
        }
        ZonedDateTime zonedDateTime = v13Var instanceof svi ? ((svi) v13Var).b : mwiVar.c;
        if (v13Var instanceof rvi) {
            jri jriVar = ((rvi) v13Var).b;
            if (jriVar != null) {
                strD = jriVar.d();
                str = strD;
            } else {
                str = null;
            }
        } else {
            if (v13Var instanceof hwi) {
                hwi hwiVar = (hwi) v13Var;
                int i = hwiVar.b;
                int i2 = hwiVar.c;
                ZonedDateTime zonedDateTimeB = ((mwi) E6().getValue()).b();
                if (zonedDateTimeB == null) {
                    zonedDateTimeB = ZonedDateTime.now();
                }
                GregorianCalendar gregorianCalendarFrom = GregorianCalendar.from(zonedDateTimeB);
                gregorianCalendarFrom.getClass();
                gregorianCalendarFrom.set(11, i);
                gregorianCalendarFrom.set(12, i2);
                strD = gregorianCalendarFrom.toInstant().toString();
                strD.getClass();
            } else if (v13Var instanceof gwi) {
                gwi gwiVar = (gwi) v13Var;
                int i3 = gwiVar.b;
                int i4 = gwiVar.c;
                int i5 = gwiVar.d;
                ZonedDateTime zonedDateTimeB2 = ((mwi) E6().getValue()).b();
                if (zonedDateTimeB2 == null) {
                    zonedDateTimeB2 = ZonedDateTime.now();
                }
                GregorianCalendar gregorianCalendarFrom2 = GregorianCalendar.from(zonedDateTimeB2);
                gregorianCalendarFrom2.getClass();
                gregorianCalendarFrom2.set(5, i3);
                gregorianCalendarFrom2.set(2, i4);
                gregorianCalendarFrom2.set(1, i5);
                strD = gregorianCalendarFrom2.toInstant().toString();
                strD.getClass();
            } else if (v13Var instanceof xvi) {
                jri jriVar2 = this.m;
                if (jriVar2 != null) {
                    strD = jriVar2.d();
                } else {
                    str = null;
                }
            } else {
                strD = mwiVar.b;
            }
            str = strD;
        }
        if (v13Var instanceof yvi) {
            z2 = true;
        } else {
            z2 = v13Var instanceof ovi ? false : mwiVar.d;
        }
        if (v13Var instanceof xvi) {
            numValueOf = Integer.valueOf(R.string.live_share_settings_end_time_update_error);
        } else if (v13Var instanceof tvi) {
            numValueOf = Integer.valueOf(R.string.live_share_settings_turn_off_error);
        } else {
            if (!(v13Var instanceof pvi)) {
                if (v13Var instanceof ovi) {
                    num = null;
                } else {
                    numValueOf = mwiVar.e;
                }
                rj00 rj00Var = this.g.p0;
                wu9 wu9Var = rj00Var != null ? new wu9(rj00Var.c()) : null;
                if (v13Var instanceof bwi) {
                    z3 = true;
                } else if (!(v13Var instanceof awi) || (v13Var instanceof vvi) || (v13Var instanceof tvi)) {
                    z3 = false;
                } else {
                    z3 = mwiVar.g;
                }
                if (v13Var instanceof uvi) {
                    z4 = true;
                } else {
                    if (!(v13Var instanceof vvi) && !(v13Var instanceof tvi)) {
                        z5 = mwiVar.h;
                    }
                    z4 = z5;
                }
                i1r i1rVar = mwiVar.i;
                i1rVar.getClass();
                return new mwi(z, str, zonedDateTime, z2, num, wu9Var, z3, z4, i1rVar);
            }
            numValueOf = Integer.valueOf(R.string.live_share_settings_end_time_in_past_error);
        }
        num = numValueOf;
        rj00 rj00Var2 = this.g.p0;
        wu9 wu9Var2 = rj00Var2 != null ? new wu9(rj00Var2.c()) : null;
        if (v13Var instanceof bwi) {
            z3 = true;
        } else if (!(v13Var instanceof awi)) {
            z3 = false;
        } else {
            z3 = mwiVar.g;
        }
        if (v13Var instanceof uvi) {
            z4 = true;
        } else {
            if (!(v13Var instanceof vvi)) {
                z5 = mwiVar.h;
            }
            z4 = z5;
        }
        i1r i1rVar2 = mwiVar.i;
        i1rVar2.getClass();
        return new mwi(z, str, zonedDateTime, z2, num, wu9Var2, z3, z4, i1rVar2);
    }

    public final void H6(n73 n73Var) {
        ln1.f0(a930.G(this), null, null, new lki((Object) this, (Object) n73Var, (Continuation) null, (byte) 6), 3);
    }

    public final void I6() {
        String str;
        try {
            if (Instant.parse(((mwi) E6().getValue()).b).compareTo(Instant.now()) >= 0) {
                String str2 = ((mwi) E6().getValue()).b;
                jri jriVar = this.m;
                Continuation continuation = null;
                if (Intrinsics.f(str2, jriVar != null ? jriVar.d() : null) || (str = ((mwi) E6().getValue()).b) == null) {
                    return;
                }
                ln1.f0(a930.G(this), null, null, new yz0(this, str, continuation, (byte) 9), 3);
                return;
            }
        } catch (DateTimeParseException unused) {
        }
        B6(pvi.b);
    }
}
