package defpackage;

import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import android.adservices.topics.TopicsManager;
import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b7z extends a3j {
    public final TopicsManager b;

    public b7z(TopicsManager topicsManager) {
        topicsManager.getClass();
        this.b = topicsManager;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object Q(b7z b7zVar, lxe lxeVar, Continuation<? super mxe> continuation) {
        a7z a7zVar;
        if (continuation instanceof a7z) {
            a7zVar = (a7z) continuation;
            int i = a7zVar.k;
            if ((i & Level.ALL_INT) != 0) {
                a7zVar.k = i - Level.ALL_INT;
            } else {
                a7zVar = new a7z(b7zVar, continuation);
            }
        } else {
            a7zVar = new a7z(b7zVar, continuation);
        }
        Object objO = a7zVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = a7zVar.k;
        if (i2 == 0) {
            hzg.W(objO);
            GetTopicsRequest getTopicsRequestO = b7zVar.O(lxeVar);
            a7zVar.h = b7zVar;
            a7zVar.k = 1;
            d74 d74Var = new d74(1, ozg.b(a7zVar));
            d74Var.q();
            b7zVar.b.getTopics(getTopicsRequestO, new lz1((byte) 1), new bl6(d74Var));
            objO = d74Var.o();
            if (objO == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b7zVar = a7zVar.h;
            hzg.W(objO);
        }
        GetTopicsResponse getTopicsResponse = (GetTopicsResponse) objO;
        b7zVar.getClass();
        getTopicsResponse.getClass();
        ArrayList arrayList = new ArrayList();
        for (Topic topic : getTopicsResponse.getTopics()) {
            arrayList.add(new w6z(topic.getTaxonomyVersion(), topic.getTopicId(), topic.getModelVersion()));
        }
        return new mxe(arrayList);
    }

    public GetTopicsRequest O(lxe lxeVar) {
        lxeVar.getClass();
        GetTopicsRequest getTopicsRequestBuild = q61.a().setAdsSdkName("com.google.android.gms.ads").build();
        getTopicsRequestBuild.getClass();
        return getTopicsRequestBuild;
    }

    public Object P(lxe lxeVar, Continuation<? super mxe> continuation) {
        return Q(this, lxeVar, continuation);
    }
}
