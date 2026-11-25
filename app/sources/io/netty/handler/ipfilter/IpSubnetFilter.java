package io.netty.handler.ipfilter;

import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.internal.ObjectUtil;
import java.net.Inet4Address;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
@ChannelHandler.Sharable
public class IpSubnetFilter extends AbstractRemoteAddressFilter<InetSocketAddress> {
    private final boolean acceptIfNotFound;
    private final IpFilterRuleType ipFilterRuleTypeIPv4;
    private final IpFilterRuleType ipFilterRuleTypeIPv6;
    private final IpSubnetFilterRule[] ipv4Rules;
    private final IpSubnetFilterRule[] ipv6Rules;

    public IpSubnetFilter(boolean z, List<IpSubnetFilterRule> list) {
        ObjectUtil.checkNotNull(list, "rules");
        this.acceptIfNotFound = z;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        for (IpSubnetFilterRule ipSubnetFilterRule : list) {
            ObjectUtil.checkNotNull(ipSubnetFilterRule, "rule");
            if (ipSubnetFilterRule.getFilterRule() instanceof IpSubnetFilterRule.Ip4SubnetFilterRule) {
                arrayList.add(ipSubnetFilterRule);
                if (ipSubnetFilterRule.ruleType() == IpFilterRuleType.ACCEPT) {
                    i++;
                } else {
                    i2++;
                }
            } else {
                arrayList2.add(ipSubnetFilterRule);
                if (ipSubnetFilterRule.ruleType() == IpFilterRuleType.ACCEPT) {
                    i4++;
                } else {
                    i3++;
                }
            }
        }
        if (i == 0 && i2 > 0) {
            this.ipFilterRuleTypeIPv4 = IpFilterRuleType.REJECT;
        } else if (i <= 0 || i2 != 0) {
            this.ipFilterRuleTypeIPv4 = null;
        } else {
            this.ipFilterRuleTypeIPv4 = IpFilterRuleType.ACCEPT;
        }
        if (i4 == 0 && i3 > 0) {
            this.ipFilterRuleTypeIPv6 = IpFilterRuleType.REJECT;
        } else if (i4 <= 0 || i3 != 0) {
            this.ipFilterRuleTypeIPv6 = null;
        } else {
            this.ipFilterRuleTypeIPv6 = IpFilterRuleType.ACCEPT;
        }
        this.ipv4Rules = arrayList.isEmpty() ? null : sortAndFilter(arrayList);
        this.ipv6Rules = arrayList2.isEmpty() ? null : sortAndFilter(arrayList2);
    }

    private static IpSubnetFilterRule[] sortAndFilter(List<IpSubnetFilterRule> list) {
        Collections.sort(list);
        Iterator<IpSubnetFilterRule> it = list.iterator();
        ArrayList arrayList = new ArrayList();
        IpSubnetFilterRule next = it.hasNext() ? it.next() : null;
        if (next != null) {
            arrayList.add(next);
        }
        while (it.hasNext()) {
            IpSubnetFilterRule next2 = it.next();
            if (!next.matches(new InetSocketAddress(next2.getIpAddress(), 1))) {
                arrayList.add(next2);
                next = next2;
            }
        }
        return (IpSubnetFilterRule[]) arrayList.toArray(new IpSubnetFilterRule[0]);
    }

    @Override // io.netty.handler.ipfilter.AbstractRemoteAddressFilter
    public boolean accept(ChannelHandlerContext channelHandlerContext, InetSocketAddress inetSocketAddress) {
        int iBinarySearch;
        if (this.ipv4Rules == null || !(inetSocketAddress.getAddress() instanceof Inet4Address)) {
            IpSubnetFilterRule[] ipSubnetFilterRuleArr = this.ipv6Rules;
            if (ipSubnetFilterRuleArr != null && (iBinarySearch = Arrays.binarySearch(ipSubnetFilterRuleArr, inetSocketAddress, IpSubnetFilterRuleComparator.INSTANCE)) >= 0) {
                IpFilterRuleType ipFilterRuleType = this.ipFilterRuleTypeIPv6;
                if (ipFilterRuleType == null) {
                    return this.ipv6Rules[iBinarySearch].ruleType() == IpFilterRuleType.ACCEPT;
                }
                return ipFilterRuleType == IpFilterRuleType.ACCEPT;
            }
        } else {
            int iBinarySearch2 = Arrays.binarySearch(this.ipv4Rules, inetSocketAddress, IpSubnetFilterRuleComparator.INSTANCE);
            if (iBinarySearch2 >= 0) {
                IpFilterRuleType ipFilterRuleType2 = this.ipFilterRuleTypeIPv4;
                if (ipFilterRuleType2 == null) {
                    return this.ipv4Rules[iBinarySearch2].ruleType() == IpFilterRuleType.ACCEPT;
                }
                return ipFilterRuleType2 == IpFilterRuleType.ACCEPT;
            }
        }
        return this.acceptIfNotFound;
    }

    public IpSubnetFilter(boolean z, IpSubnetFilterRule... ipSubnetFilterRuleArr) {
        this(z, (List<IpSubnetFilterRule>) Arrays.asList((Object[]) ObjectUtil.checkNotNull(ipSubnetFilterRuleArr, "rules")));
    }

    public IpSubnetFilter(List<IpSubnetFilterRule> list) {
        this(true, list);
    }

    public IpSubnetFilter(IpSubnetFilterRule... ipSubnetFilterRuleArr) {
        this(true, (List<IpSubnetFilterRule>) Arrays.asList((Object[]) ObjectUtil.checkNotNull(ipSubnetFilterRuleArr, "rules")));
    }
}
