package defpackage;

import android.health.connect.HealthConnectManager;
import android.health.connect.datatypes.DistanceRecord;
import android.health.connect.datatypes.ElevationGainedRecord;
import android.health.connect.datatypes.ExerciseSessionRecord;
import android.health.connect.datatypes.Metadata;
import android.health.connect.datatypes.Record;
import android.health.connect.datatypes.units.Length;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jlf extends lwx implements Function1 {
    public List h;
    public boolean i;
    public final /* synthetic */ llf j;
    public final /* synthetic */ List k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jlf(llf llfVar, List list, Continuation continuation) {
        super(1, continuation);
        this.j = llfVar;
        this.k = list;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new jlf(this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((jlf) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Record recordBuild;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (z) {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            List list = this.h;
            hzg.W(obj);
            return obj;
        }
        hzg.W(obj);
        List list2 = this.k;
        this.h = list2;
        this.i = true;
        d74 d74Var = new d74(1, ozg.b(this));
        d74Var.q();
        llf llfVar = this.j;
        HealthConnectManager healthConnectManager = llfVar.d;
        List<r6s> list3 = list2;
        ArrayList arrayList = new ArrayList(jz4.q(10, list3));
        for (r6s r6sVar : list3) {
            r6sVar.getClass();
            if (r6sVar instanceof zj9) {
                zj9 zj9Var = (zj9) r6sVar;
                Metadata metadataA = n7.A(zj9Var.f);
                Instant instant = zj9Var.a;
                Instant instant2 = zj9Var.c;
                Length lengthFromMeters = Length.fromMeters(zj9Var.e.a());
                lengthFromMeters.getClass();
                DistanceRecord.Builder builder = new DistanceRecord.Builder(metadataA, instant, instant2, lengthFromMeters);
                ZoneOffset zoneOffset = zj9Var.b;
                if (zoneOffset != null) {
                    builder.setStartZoneOffset(zoneOffset);
                }
                ZoneOffset zoneOffset2 = zj9Var.d;
                if (zoneOffset2 != null) {
                    builder.setEndZoneOffset(zoneOffset2);
                }
                recordBuild = builder.build();
                recordBuild.getClass();
            } else if (r6sVar instanceof l0a) {
                l0a l0aVar = (l0a) r6sVar;
                Metadata metadataA2 = n7.A(l0aVar.f);
                Instant instant3 = l0aVar.a;
                Instant instant4 = l0aVar.c;
                Length lengthFromMeters2 = Length.fromMeters(l0aVar.e.a());
                lengthFromMeters2.getClass();
                ElevationGainedRecord.Builder builder2 = new ElevationGainedRecord.Builder(metadataA2, instant3, instant4, lengthFromMeters2);
                ZoneOffset zoneOffset3 = l0aVar.b;
                if (zoneOffset3 != null) {
                    builder2.setStartZoneOffset(zoneOffset3);
                }
                ZoneOffset zoneOffset4 = l0aVar.d;
                if (zoneOffset4 != null) {
                    builder2.setEndZoneOffset(zoneOffset4);
                }
                recordBuild = builder2.build();
                recordBuild.getClass();
            } else {
                if (!(r6sVar instanceof s0b)) {
                    i1f.i(r6sVar, "Unsupported record ");
                    return null;
                }
                s0b s0bVar = (s0b) r6sVar;
                Metadata metadataA3 = n7.A(s0bVar.f);
                Instant instant5 = s0bVar.a;
                Instant instant6 = s0bVar.c;
                Integer num = (Integer) eug.c.get(Integer.valueOf(s0bVar.e));
                ExerciseSessionRecord.Builder builder3 = new ExerciseSessionRecord.Builder(metadataA3, instant5, instant6, num != null ? num.intValue() : 0);
                ZoneOffset zoneOffset5 = s0bVar.b;
                if (zoneOffset5 != null) {
                    builder3.setStartZoneOffset(zoneOffset5);
                }
                ZoneOffset zoneOffset6 = s0bVar.d;
                if (zoneOffset6 != null) {
                    builder3.setEndZoneOffset(zoneOffset6);
                }
                List list4 = s0bVar.h;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, list4));
                Iterator it = list4.iterator();
                if (it.hasNext()) {
                    if (it.next() == null) {
                        throw null;
                    }
                    rbc.f();
                    return null;
                }
                builder3.setLaps(arrayList2);
                List list5 = s0bVar.g;
                ArrayList arrayList3 = new ArrayList(jz4.q(10, list5));
                Iterator it2 = list5.iterator();
                if (it2.hasNext()) {
                    if (it2.next() == null) {
                        throw null;
                    }
                    rbc.f();
                    return null;
                }
                builder3.setSegments(arrayList3);
                recordBuild = builder3.build();
                recordBuild.getClass();
            }
            arrayList.add(recordBuild);
        }
        healthConnectManager.insertRecords(arrayList, llfVar.b, new bl6(d74Var));
        Object objO = d74Var.o();
        vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
        return objO == vo6Var ? vo6Var : objO;
    }
}
