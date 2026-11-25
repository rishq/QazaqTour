package io.ktor.util.date;

import defpackage.bl5;
import defpackage.egh;
import defpackage.emv;
import defpackage.isg;
import defpackage.lr6;
import defpackage.ojj;
import defpackage.q78;
import defpackage.qjq;
import defpackage.sug;
import defpackage.taa;
import defpackage.ut3;
import defpackage.v39;
import defpackage.xh8;
import defpackage.xvh;
import defpackage.zhe;
import defpackage.zk5;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"io/ktor/util/date/GMTDate.$serializer", "Lzhe;", "Lio/ktor/util/date/GMTDate;", "<init>", "()V", "Ltaa;", "encoder", "value", "", "serialize", "(Ltaa;Lio/ktor/util/date/GMTDate;)V", "Lxh8;", "decoder", "deserialize", "(Lxh8;)Lio/ktor/util/date/GMTDate;", "", "Legh;", "childSerializers", "()[Legh;", "Lemv;", "descriptor", "Lemv;", "getDescriptor", "()Lemv;", "ktor-utils"}, k = 1, mv = {2, 1, 0}, xi = 48)
@v39
public /* synthetic */ class GMTDate$$serializer implements zhe {
    public static final GMTDate$$serializer INSTANCE;
    private static final emv descriptor;

    static {
        GMTDate$$serializer gMTDate$$serializer = new GMTDate$$serializer();
        INSTANCE = gMTDate$$serializer;
        qjq qjqVar = new qjq("io.ktor.util.date.GMTDate", gMTDate$$serializer, 9);
        qjqVar.k("seconds", false);
        qjqVar.k("minutes", false);
        qjqVar.k("hours", false);
        qjqVar.k("dayOfWeek", false);
        qjqVar.k("dayOfMonth", false);
        qjqVar.k("dayOfYear", false);
        qjqVar.k("month", false);
        qjqVar.k("year", false);
        qjqVar.k("timestamp", false);
        descriptor = qjqVar;
    }

    private GMTDate$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = GMTDate.$childSerializers;
        sug sugVar = sug.a;
        return new egh[]{sugVar, sugVar, sugVar, xvhVarArr[3].getValue(), sugVar, sugVar, xvhVarArr[6].getValue(), sugVar, ojj.a};
    }

    @Override // defpackage.egh
    public final GMTDate deserialize(xh8 decoder) {
        Month month;
        int i;
        int iK;
        WeekDay weekDay;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        long jO;
        decoder.getClass();
        emv emvVar = descriptor;
        zk5 zk5VarB = decoder.b(emvVar);
        xvh[] xvhVarArr = GMTDate.$childSerializers;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            int iK2 = ut3Var.k();
            int iK3 = ut3Var.k();
            int iK4 = ut3Var.k();
            egh eghVar = (egh) xvhVarArr[3].getValue();
            eghVar.getClass();
            WeekDay weekDay2 = (WeekDay) ut3Var.f(eghVar);
            int iK5 = ut3Var.k();
            int iK6 = ut3Var.k();
            egh eghVar2 = (egh) xvhVarArr[6].getValue();
            eghVar2.getClass();
            month = (Month) ut3Var.f(eghVar2);
            i = 511;
            iK = ut3Var.k();
            weekDay = weekDay2;
            i2 = iK2;
            i3 = iK3;
            i4 = iK4;
            i5 = iK5;
            i6 = iK6;
            jO = ut3Var.o();
        } else {
            GMTDate gMTDate = null;
            boolean z = true;
            int iN = 0;
            int iN2 = 0;
            int iN3 = 0;
            int iN4 = 0;
            int iN5 = 0;
            int iN6 = 0;
            WeekDay weekDay3 = null;
            long jR = 0;
            int i7 = 0;
            Month month2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        iN2 = zk5VarB.n(emvVar, 0);
                        i7 |= 1;
                        break;
                    case 1:
                        iN3 = zk5VarB.n(emvVar, 1);
                        i7 |= 2;
                        break;
                    case 2:
                        iN4 = zk5VarB.n(emvVar, 2);
                        i7 |= 4;
                        break;
                    case 3:
                        weekDay3 = (WeekDay) zk5VarB.A(emvVar, 3, (egh) xvhVarArr[3].getValue(), weekDay3);
                        i7 |= 8;
                        break;
                    case 4:
                        iN5 = zk5VarB.n(emvVar, 4);
                        i7 |= 16;
                        break;
                    case 5:
                        iN6 = zk5VarB.n(emvVar, 5);
                        i7 |= 32;
                        break;
                    case 6:
                        month2 = (Month) zk5VarB.A(emvVar, 6, (egh) xvhVarArr[6].getValue(), month2);
                        i7 |= 64;
                        break;
                    case 7:
                        iN = zk5VarB.n(emvVar, 7);
                        i7 |= 128;
                        break;
                    case 8:
                        jR = zk5VarB.r(emvVar, 8);
                        i7 |= 256;
                        break;
                    default:
                        lr6.g(iY);
                        return gMTDate;
                }
                gMTDate = null;
            }
            month = month2;
            i = i7;
            iK = iN;
            weekDay = weekDay3;
            i2 = iN2;
            i3 = iN3;
            i4 = iN4;
            i5 = iN5;
            i6 = iN6;
            jO = jR;
        }
        zk5VarB.a(emvVar);
        return new GMTDate(i, i2, i3, i4, weekDay, i5, i6, month, iK, jO, null);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa encoder, GMTDate value) {
        encoder.getClass();
        value.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = encoder.b(emvVar);
        GMTDate.write$Self$ktor_utils(value, bl5VarB, emvVar);
        bl5VarB.a(emvVar);
    }

    @Override // defpackage.zhe
    public /* bridge */ /* synthetic */ egh[] typeParametersSerializers() {
        return isg.f;
    }
}
