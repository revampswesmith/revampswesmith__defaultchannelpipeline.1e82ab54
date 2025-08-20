/*
 * Copyright 2013 The Netty Project
 *
 * The Netty Project licenses this file to you under the Apache License,
 * version 2.0 (the "License"); you may not use this file except in compliance
 * with the License. You may obtain a copy of the License at:
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations
 * under the License.
 */

import java.net.SocketAddress;


public class DefaultChannelHandlerInvoker implements ChannelHandlerInvoker {

    private final EventExecutor executor;

    public DefaultChannelHandlerInvoker(EventExecutor executor) {
        if (executor == null) {
            throw new NullPointerException("executor");
        }

        this.executor = executor;
    }

    @Override
    public EventExecutor executor() {
        return executor;
    }

    @Override
    public void invokeChannelRegistered(final ChannelHandlerContext ctx) {
    }

    @Override
    public void invokeChannelUnregistered(final ChannelHandlerContext ctx) {
    }

    @Override
    public void invokeChannelActive(final ChannelHandlerContext ctx) {
    }

    @Override
    public void invokeChannelInactive(final ChannelHandlerContext ctx) {
    }

    @Override
    public void invokeExceptionCaught(final ChannelHandlerContext ctx, final Throwable cause) {
    }

    @Override
    public void invokeUserEventTriggered(final ChannelHandlerContext ctx, final Object event) {
    }

    @Override
    public void invokeChannelRead(final ChannelHandlerContext ctx, final Object msg) {
    }

    @Override
    public void invokeChannelReadComplete(final ChannelHandlerContext ctx) {
    }

    @Override
    public void invokeChannelWritabilityChanged(final ChannelHandlerContext ctx) {
    }

    @Override
    public void invokeBind(
            final ChannelHandlerContext ctx, final SocketAddress localAddress, final ChannelPromise promise) {
    }

    @Override
    public void invokeConnect(
            final ChannelHandlerContext ctx,
            final SocketAddress remoteAddress, final SocketAddress localAddress, final ChannelPromise promise) {
    }

    @Override
    public void invokeDisconnect(final ChannelHandlerContext ctx, final ChannelPromise promise) {
    }

    @Override
    public void invokeClose(final ChannelHandlerContext ctx, final ChannelPromise promise) {
    }

    @Override
    public void invokeDeregister(final ChannelHandlerContext ctx, final ChannelPromise promise) {
    }

    @Override
    public void invokeRead(final ChannelHandlerContext ctx) {
    }

    @Override
    public void invokeWrite(ChannelHandlerContext ctx, Object msg, ChannelPromise promise) {
    }

    @Override
    public void invokeFlush(final ChannelHandlerContext ctx) {
    }

    private void safeExecuteInbound(Runnable task, Object msg) {
    }

    private void safeExecuteOutbound(Runnable task, ChannelPromise promise) {
    }
    private void safeExecuteOutbound(Runnable task, ChannelPromise promise, Object msg) {
    }
}