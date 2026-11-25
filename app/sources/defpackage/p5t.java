package defpackage;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\nH§@¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lp5t;", "", "Lvy9;", "editGroupRequest", "Llbt;", "Lwy9;", "b", "(Lvy9;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "groupId", "Lzy9;", "editItemRequest", "Laz9;", "a", "(JLzy9;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "QazaqTour:explore-report-issue-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface p5t {
    @lro("edits/groups/{id}/items")
    Object a(@pqp("id") long j, @sf3 zy9 zy9Var, Continuation<? super lbt<az9>> continuation);

    @lro("edits/groups")
    Object b(@sf3 vy9 vy9Var, Continuation<? super lbt<wy9>> continuation);
}
