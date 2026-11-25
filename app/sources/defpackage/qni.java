package defpackage;

import com.qazaqtour.model.rpc.response.UserListCollectionResponse;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qni implements x3e, nyq {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ qni(Function1 function1, byte b) {
        this.b = b;
        this.c = function1;
    }

    @Override // defpackage.x3e
    public Object apply(Object obj) throws Exception {
        byte b = this.b;
        whn whnVar = whn.b;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                obj.getClass();
                return (njn) ((oni) function1).invoke(obj);
            case 1:
                obj.getClass();
                return (njn) ((oni) function1).invoke(obj);
            case 2:
                obj.getClass();
                return (Long) ((y5i) function1).invoke(obj);
            case 3:
            case 22:
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
            default:
                obj.getClass();
                return (d220) ((gzh) function1).invoke(obj);
            case 4:
                obj.getClass();
                ((nwh) function1).invoke(obj);
                return whnVar;
            case 5:
                obj.getClass();
                return (njn) ((oni) function1).invoke(obj);
            case 6:
                obj.getClass();
                return (njn) ((oni) function1).invoke(obj);
            case 7:
                obj.getClass();
                return (njn) ((oni) function1).invoke(obj);
            case 8:
                obj.getClass();
                return (njn) ((b91) function1).invoke(obj);
            case 9:
                obj.getClass();
                return (Long) ((y5i) function1).invoke(obj);
            case 10:
                obj.getClass();
                return (xd5) ((nwh) function1).invoke(obj);
            case 11:
                obj.getClass();
                return (xd5) ((nwh) function1).invoke(obj);
            case 12:
                obj.getClass();
                return (njn) ((y5i) function1).invoke(obj);
            case 13:
                obj.getClass();
                ((lb8) function1).invoke(obj);
                return whnVar;
            case 14:
                obj.getClass();
                return (Integer) ((y5i) function1).invoke(obj);
            case 15:
                obj.getClass();
                return (njn) ((roi) function1).invoke(obj);
            case 16:
                obj.getClass();
                return (d220) ((y5i) function1).invoke(obj);
            case 17:
                obj.getClass();
                return (UserListCollectionResponse) ((w94) function1).invoke(obj);
            case 18:
                obj.getClass();
                return (njn) ((bz0) function1).invoke(obj);
            case 19:
                obj.getClass();
                return (h220) ((loi) function1).invoke(obj);
            case 20:
                obj.getClass();
                return (h220) ((loi) function1).invoke(obj);
            case 21:
                obj.getClass();
                ((y5i) function1).invoke(obj);
                return whnVar;
            case 23:
                obj.getClass();
                return (njn) ((loi) function1).invoke(obj);
            case 24:
                obj.getClass();
                ((y5i) function1).invoke(obj);
                return whnVar;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                obj.getClass();
                return (h220) ((y5i) function1).invoke(obj);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                obj.getClass();
                return (h220) ((voi) function1).invoke(obj);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                obj.getClass();
                return (h220) ((loi) function1).invoke(obj);
        }
    }

    @Override // defpackage.nyq
    public boolean test(Object obj) {
        byte b = this.b;
        Function1 function1 = this.c;
        switch (b) {
            case 3:
                obj.getClass();
                return ((Boolean) ((w94) function1).invoke(obj)).booleanValue();
            case 22:
                obj.getClass();
                return ((Boolean) ((y5i) function1).invoke(obj)).booleanValue();
            default:
                obj.getClass();
                return ((Boolean) ((y5i) function1).invoke(obj)).booleanValue();
        }
    }
}
