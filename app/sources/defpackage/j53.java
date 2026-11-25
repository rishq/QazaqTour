package defpackage;

import android.hardware.SensorEvent;
import android.hardware.SensorManager;
import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j53 implements add {
    public final /* synthetic */ add b;
    public final /* synthetic */ m53 c;
    public final /* synthetic */ els d;
    public final /* synthetic */ els e;
    public final /* synthetic */ els f;
    public final /* synthetic */ float[] g;
    public final /* synthetic */ g53 h;
    public final /* synthetic */ float[] i;

    public j53(add addVar, m53 m53Var, els elsVar, els elsVar2, els elsVar3, float[] fArr, g53 g53Var, float[] fArr2) {
        this.b = addVar;
        this.c = m53Var;
        this.d = elsVar;
        this.e = elsVar2;
        this.f = elsVar3;
        this.g = fArr;
        this.h = g53Var;
        this.i = fArr2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        i53 i53Var;
        if (continuation instanceof i53) {
            i53Var = (i53) continuation;
            int i = i53Var.i;
            if ((i & Level.ALL_INT) != 0) {
                i53Var.i = i - Level.ALL_INT;
            } else {
                i53Var = new i53(this, continuation);
            }
        } else {
            i53Var = new i53(this, continuation);
        }
        Object obj2 = i53Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = i53Var.i;
        if (i2 == 0) {
            hzg.W(obj2);
            SensorEvent sensorEvent = (SensorEvent) obj;
            m53 m53Var = this.c;
            if (!m53Var.f) {
                m53Var.f = true;
                int type = sensorEvent.sensor.getType();
                float[] fArr = sensorEvent.values;
                fArr.getClass();
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) "");
                int i3 = 0;
                for (float f : fArr) {
                    i3++;
                    if (i3 > 1) {
                        sb.append((CharSequence) ", ");
                    }
                    sb.append((CharSequence) String.valueOf(f));
                }
                sb.append((CharSequence) "");
                tfj.i(m53Var.b.a(), "BearingEmitter", "Received first bearing reading: sensor = [" + type + "], values = [" + sb.toString() + "]", null, 12);
            }
            int type2 = sensorEvent.sensor.getType();
            els elsVar = this.e;
            els elsVar2 = this.f;
            els elsVar3 = this.d;
            if (type2 == 1) {
                float[] fArr2 = sensorEvent.values;
                fArr2.getClass();
                float[] fArr3 = (float[]) elsVar.b;
                if (fArr3 != null) {
                    int length = fArr2.length;
                    for (int i4 = 0; i4 < length; i4++) {
                        float f2 = fArr3[i4];
                        fArr3[i4] = u.a(fArr2[i4], f2, 0.45f, f2);
                    }
                    fArr2 = fArr3;
                }
                elsVar.b = fArr2;
            } else if (type2 == 2) {
                float[] fArr4 = sensorEvent.values;
                fArr4.getClass();
                float[] fArr5 = (float[]) elsVar2.b;
                if (fArr5 != null) {
                    int length2 = fArr4.length;
                    for (int i5 = 0; i5 < length2; i5++) {
                        float f3 = fArr5[i5];
                        fArr5[i5] = u.a(fArr4[i5], f3, 0.45f, f3);
                    }
                    fArr4 = fArr5;
                }
                elsVar2.b = fArr4;
            } else if (type2 == 11) {
                elsVar3.b = sensorEvent.values;
            }
            Object obj3 = elsVar3.b;
            float[] fArr6 = this.g;
            if (obj3 != null) {
                SensorManager.getRotationMatrixFromVector(fArr6, (float[]) obj3);
            } else {
                SensorManager.getRotationMatrix(fArr6, null, (float[]) elsVar.b, (float[]) elsVar2.b);
            }
            Object objC = this.h.c(fArr6, this.i);
            i53Var.i = 1;
            if (this.b.emit(objC, i53Var) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj2);
        }
        return Unit.a;
    }
}
