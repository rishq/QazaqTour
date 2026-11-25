package defpackage;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import com.google.android.material.textfield.TextInputEditText;
import io.ktor.network.sockets.SocketOptions;
import io.ktor.network.sockets.TcpSocketBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class byx implements Function1 {
    public final /* synthetic */ byte b;

    /* JADX WARN: Code duplicated, block: B:28:0x00ac  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iOffsetByCodePoints;
        switch (this.b) {
            case 0:
                ((cyx) obj).getClass();
                return Unit.a;
            case 1:
                ((cyx) obj).getClass();
                return Unit.a;
            case 2:
                ((Resources) obj).getClass();
                return Boolean.TRUE;
            case 3:
                ((Resources) obj).getClass();
                return Boolean.FALSE;
            case 4:
                a7y a7yVar = (a7y) obj;
                a7yVar.getClass();
                return Long.valueOf(a7yVar.f);
            case 5:
                ((idq) obj).getClass();
                return Unit.a;
            case 6:
                ((gby) obj).getClass();
                return Unit.a;
            case 7:
                ((fhm) obj).getClass();
                return Unit.a;
            case 8:
                ((Float) obj).getClass();
                return Unit.a;
            case 9:
                return TcpSocketBuilder.connect$lambda$0((SocketOptions.TCPClientSocketOptions) obj);
            case 10:
                return TcpSocketBuilder.bind$lambda$3((SocketOptions.AcceptorOptions) obj);
            case 11:
                return TcpSocketBuilder.connect$lambda$2((SocketOptions.TCPClientSocketOptions) obj);
            case 12:
                return TcpSocketBuilder.bind$lambda$1((SocketOptions.AcceptorOptions) obj);
            case 13:
                ValueAnimator valueAnimator = (ValueAnimator) obj;
                valueAnimator.getClass();
                valueAnimator.setDuration(50L);
                return Unit.a;
            case 14:
                ValueAnimator valueAnimator2 = (ValueAnimator) obj;
                valueAnimator2.getClass();
                valueAnimator2.setDuration(50L);
                return Unit.a;
            case 15:
                nhy nhyVar = (nhy) obj;
                return nhyVar.a + "," + nhyVar.b;
            case 16:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                kiv.a(mivVar);
                return Unit.a;
            case 17:
                ((eny) obj).getClass();
                return Unit.a;
            case 18:
                ((eny) obj).getClass();
                return Unit.a;
            case 19:
                ((eny) obj).getClass();
                return Unit.a;
            case 20:
                ((eny) obj).getClass();
                return Unit.a;
            case 21:
                ((eny) obj).getClass();
                return Unit.a;
            case 22:
                ((eny) obj).getClass();
                return Unit.a;
            case 23:
                aly alyVar = (aly) obj;
                String str = alyVar.g.c;
                long j = alyVar.f;
                int i = tny.c;
                int i2 = (int) (j & 4294967295L);
                if (i2 > 0) {
                    r8a r8aVarY = iaj.Y();
                    if (r8aVarY != null) {
                        int iB = r8aVarY.b(i2 - 1, str);
                        if (iB >= 0) {
                            iOffsetByCodePoints = iB;
                        } else if (i2 <= 0) {
                            iOffsetByCodePoints = -1;
                        } else {
                            iOffsetByCodePoints = Character.offsetByCodePoints(str, i2, -1);
                        }
                    } else if (i2 <= 0) {
                        iOffsetByCodePoints = -1;
                    } else {
                        iOffsetByCodePoints = Character.offsetByCodePoints(str, i2, -1);
                    }
                } else {
                    iOffsetByCodePoints = -1;
                }
                if (iOffsetByCodePoints == -1) {
                    return null;
                }
                return new qv8(((int) (alyVar.f & 4294967295L)) - iOffsetByCodePoints, 0);
            case 24:
                aly alyVar2 = (aly) obj;
                int iD = alyVar2.d();
                if (iD == -1) {
                    return null;
                }
                long jG = alyVar2.g();
                int i3 = tny.c;
                return new qv8(0, iD - ((int) (jG & 4294967295L)));
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                aly alyVar3 = (aly) obj;
                Integer numF = alyVar3.f();
                if (numF == null) {
                    return null;
                }
                int iIntValue = numF.intValue();
                long jG2 = alyVar3.g();
                int i4 = tny.c;
                return new qv8(((int) (jG2 & 4294967295L)) - iIntValue, 0);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                aly alyVar4 = (aly) obj;
                Integer numE = alyVar4.e();
                if (numE == null) {
                    return null;
                }
                int iIntValue2 = numE.intValue();
                long jG3 = alyVar4.g();
                int i5 = tny.c;
                return new qv8(0, iIntValue2 - ((int) (jG3 & 4294967295L)));
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                aly alyVar5 = (aly) obj;
                Integer numC = alyVar5.c();
                if (numC == null) {
                    return null;
                }
                int iIntValue3 = numC.intValue();
                long jG4 = alyVar5.g();
                int i6 = tny.c;
                return new qv8(((int) (jG4 & 4294967295L)) - iIntValue3, 0);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                aly alyVar6 = (aly) obj;
                Integer numB = alyVar6.b();
                if (numB == null) {
                    return null;
                }
                int iIntValue4 = numB.intValue();
                long jG5 = alyVar6.g();
                int i7 = tny.c;
                return new qv8(0, iIntValue4 - ((int) (jG5 & 4294967295L)));
            default:
                View view = (View) obj;
                view.getClass();
                return Boolean.valueOf(view instanceof TextInputEditText);
        }
    }

    public /* synthetic */ byx(byte b) {
        this.b = b;
    }
}
