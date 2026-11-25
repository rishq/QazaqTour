package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class slc {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class a extends yk6 {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return slc.this.getFeedItemsAndVersions(this);
        }
    }

    private final tlc getActivityPhotoAdditionsApiVersion() {
        return new tlc(qlc.ACTIVITY_PHOTOS_UPLOADED_API_VALUE, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getListItemAddedApiVersion(Continuation<? super tlc> continuation) {
        return new tlc(qlc.LIST_ITEM_ADDED_API_VALUE, 1);
    }

    private final tlc getTrailPhotoAdditionsApiVersion() {
        return new tlc(qlc.TRAIL_PHOTOS_UPLOADED_API_VALUE, 1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getFeedItemsAndVersions(Continuation<? super List<tlc>> continuation) {
        a aVar;
        Object[] objArr;
        int i;
        Object[] objArr2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i2 = aVar.label;
            if ((i2 & Level.ALL_INT) != 0) {
                aVar.label = i2 - Level.ALL_INT;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.result;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i3 = aVar.label;
        if (i3 == 0) {
            hzg.W(obj);
            objArr = new tlc[3];
            aVar.L$0 = objArr;
            aVar.L$1 = objArr;
            aVar.I$0 = 0;
            aVar.label = 1;
            Object listItemAddedApiVersion = getListItemAddedApiVersion(aVar);
            if (listItemAddedApiVersion == obj2) {
                return obj2;
            }
            i = 0;
            obj = listItemAddedApiVersion;
            objArr2 = objArr;
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = aVar.I$0;
            objArr = (tlc[]) aVar.L$1;
            objArr2 = (tlc[]) aVar.L$0;
            hzg.W(obj);
        }
        objArr[i] = obj;
        objArr2[1] = getActivityPhotoAdditionsApiVersion();
        objArr2[2] = getTrailPhotoAdditionsApiVersion();
        return w52.v(objArr2);
    }
}
