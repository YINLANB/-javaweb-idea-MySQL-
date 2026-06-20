<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>成绩趋势图</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/x-admin.css" media="all">
    <script src="https://cdn.jsdelivr.net/npm/echarts@5.4.3/dist/echarts.min.js"></script>
    <style>
        .chart-container {
            width: 100%;
            min-height: 500px;
            padding: 20px;
            box-sizing: border-box;
        }
        #scoreChart {
            width: 100%;
            height: 480px;
        }
        .no-data-tip {
            text-align: center;
            padding: 80px 0;
            color: #999;
        }
        .no-data-tip .tip-icon {
            font-size: 60px;
            color: #ddd;
            margin-bottom: 15px;
        }
        .no-data-tip .tip-text {
            font-size: 16px;
            color: #999;
            margin-bottom: 8px;
        }
        .no-data-tip .tip-sub {
            font-size: 13px;
            color: #bbb;
        }
        .info-bar {
            padding: 12px 20px;
            background: #f8f8f8;
            border-bottom: 1px solid #eee;
            font-size: 14px;
            color: #666;
        }
        .info-bar span {
            color: #FF5722;
            font-weight: bold;
        }
        .stat-cards {
            display: flex;
            gap: 20px;
            padding: 20px;
        }
        .stat-card {
            flex: 1;
            background: #fff;
            border-radius: 8px;
            padding: 20px;
            text-align: center;
            box-shadow: 0 2px 8px rgba(0,0,0,0.06);
            border: 1px solid #f0f0f0;
        }
        .stat-card .stat-value {
            font-size: 28px;
            font-weight: bold;
            color: #333;
            margin-bottom: 6px;
        }
        .stat-card .stat-label {
            font-size: 13px;
            color: #999;
        }
        .stat-card:nth-child(1) .stat-value { color: #1E9FFF; }
        .stat-card:nth-child(2) .stat-value { color: #FF5722; }
        .stat-card:nth-child(3) .stat-value { color: #009688; }
        .stat-card:nth-child(4) .stat-value { color: #FFB800; }
    </style>
</head>
<body>

    <div class="x-nav">
        <span class="layui-breadcrumb">
            <a><cite>首页</cite></a>
            <a><cite>成绩趋势</cite></a>
        </span>
    </div>

    <div class="x-body">
        <div class="info-bar">
            <span>${student_name}</span> 的成绩趋势分析
            &nbsp;&nbsp;|&nbsp;&nbsp;共 <span>${record_count}</span> 次考试记录
        </div>

        <div class="stat-cards" id="statCards" style="display:none;">
            <div class="stat-card">
                <div class="stat-value" id="avgScore">--</div>
                <div class="stat-label">平均得分</div>
            </div>
            <div class="stat-card">
                <div class="stat-value" id="maxScore">--</div>
                <div class="stat-label">最高得分</div>
            </div>
            <div class="stat-card">
                <div class="stat-value" id="minScore">--</div>
                <div class="stat-label">最低得分</div>
            </div>
            <div class="stat-card">
                <div class="stat-value" id="totalExams">--</div>
                <div class="stat-label">考试次数</div>
            </div>
        </div>

        <c:choose>
            <c:when test="${record_count == 0}">
                <div class="no-data-tip">
                    <div class="tip-icon">&#xe60e;</div>
                    <div class="tip-text">暂无考试记录</div>
                    <div class="tip-sub">完成考试后，这里将展示您的成绩变化趋势</div>
                </div>
            </c:when>
            <c:otherwise>
                <div class="chart-container">
                    <div id="scoreChart"></div>
                </div>
            </c:otherwise>
        </c:choose>
    </div>

    <script src="${pageContext.request.contextPath}/lib/layui/layui.js" charset="utf-8"></script>
    <script src="${pageContext.request.contextPath}/js/x-layui.js" charset="utf-8"></script>
    <script src="${pageContext.request.contextPath}/js/jquery2.js" charset="utf-8"></script>
    <script src="${pageContext.request.contextPath}/js/js.js" charset="utf-8"></script>
    <script>
        layui.use(['element'], function() {
            var element = layui.element();
        });

        <c:if test="${record_count > 0}">
        $(document).ready(function() {
            loadTrendData();
        });

        function loadTrendData() {
            $.ajax({
                url: 'scoretrendinfo.do?action=getTrendData',
                type: 'GET',
                dataType: 'json',
                success: function(data) {
                    if (data.hasData) {
                        renderChart(data);
                        renderStats(data);
                    } else {
                        document.getElementById('statCards').style.display = 'none';
                    }
                },
                error: function() {
                    console.error('加载成绩趋势数据失败');
                }
            });
        }

        function renderStats(data) {
            var scores = data.scores;
            if (scores.length === 0) return;

            var sum = 0, max = scores[0], min = scores[0];
            for (var i = 0; i < scores.length; i++) {
                sum += scores[i];
                if (scores[i] > max) max = scores[i];
                if (scores[i] < min) min = scores[i];
            }
            var avg = Math.round(sum / scores.length * 10) / 10;

            document.getElementById('avgScore').textContent = avg;
            document.getElementById('maxScore').textContent = max;
            document.getElementById('minScore').textContent = min;
            document.getElementById('totalExams').textContent = scores.length;
            document.getElementById('statCards').style.display = 'flex';
        }

        function renderChart(data) {
            var chartDom = document.getElementById('scoreChart');
            var myChart = echarts.init(chartDom);

            var option = {
                backgroundColor: '#ffffff',
                title: {
                    text: '成绩变化趋势',
                    subtext: '展示每次考试的得分变化',
                    left: 'center',
                    top: 15,
                    textStyle: {
                        fontSize: 18,
                        color: '#333'
                    },
                    subtextStyle: {
                        fontSize: 13,
                        color: '#999'
                    }
                },
                tooltip: {
                    trigger: 'axis',
                    backgroundColor: 'rgba(255, 255, 255, 0.95)',
                    borderColor: '#e8e8e8',
                    borderWidth: 1,
                    textStyle: {
                        color: '#333',
                        fontSize: 13
                    },
                    formatter: function(params) {
                        var idx = params[0].dataIndex;
                        var examName = data.names[idx] || '未命名考试';
                        var date = data.dates[idx] || '';
                        var score = data.scores[idx];
                        var total = data.totalScores[idx];
                        var rate = total > 0 ? Math.round(score / total * 1000) / 10 : 0;
                        var result = '<div style="font-weight:bold;margin-bottom:8px;font-size:14px;">' + examName + '</div>'
                            + '<div style="color:#999;margin-bottom:6px;">' + date + '</div>'
                            + '<div>得分：<span style="color:#FF5722;font-weight:bold;font-size:16px;">' + score + '</span> / ' + total + ' 分</div>'
                            + '<div>得分率：<span style="color:#1E9FFF;font-weight:bold;">' + rate + '%</span></div>';
                        return result;
                    }
                },
                legend: {
                    data: ['得分', '总分'],
                    top: 65,
                    textStyle: {
                        color: '#666'
                    }
                },
                grid: {
                    left: '3%',
                    right: '4%',
                    bottom: '8%',
                    top: 100,
                    containLabel: true
                },
                xAxis: {
                    type: 'category',
                    boundaryGap: false,
                    data: data.dates,
                    axisLabel: {
                        color: '#666',
                        fontSize: 12,
                        rotate: data.dates.length > 6 ? 30 : 0,
                        formatter: function(value) {
                            if (value.length > 10) {
                                return value.substring(5, 16);
                            }
                            return value;
                        }
                    },
                    axisLine: {
                        lineStyle: {
                            color: '#ddd'
                        }
                    },
                    axisTick: {
                        show: false
                    }
                },
                yAxis: {
                    type: 'value',
                    name: '分数',
                    nameTextStyle: {
                        color: '#999',
                        fontSize: 13
                    },
                    axisLabel: {
                        color: '#666',
                        fontSize: 12
                    },
                    axisLine: {
                        show: false
                    },
                    axisTick: {
                        show: false
                    },
                    splitLine: {
                        lineStyle: {
                            color: '#f0f0f0',
                            type: 'dashed'
                        }
                    }
                },
                series: [
                    {
                        name: '得分',
                        type: 'line',
                        data: data.scores,
                        smooth: true,
                        symbol: 'circle',
                        symbolSize: 10,
                        lineStyle: {
                            width: 3,
                            color: new echarts.graphic.LinearGradient(0, 0, 1, 0, [
                                { offset: 0, color: '#1E9FFF' },
                                { offset: 1, color: '#009688' }
                            ])
                        },
                        itemStyle: {
                            color: '#1E9FFF',
                            borderColor: '#fff',
                            borderWidth: 2
                        },
                        emphasis: {
                            itemStyle: {
                                color: '#FF5722',
                                borderColor: '#fff',
                                borderWidth: 3,
                                shadowBlur: 10,
                                shadowColor: 'rgba(255, 87, 34, 0.3)'
                            }
                        },
                        areaStyle: {
                            color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
                                { offset: 0, color: 'rgba(30, 159, 255, 0.25)' },
                                { offset: 1, color: 'rgba(30, 159, 255, 0.02)' }
                            ])
                        },
                        animationDuration: 1500,
                        animationEasing: 'cubicOut'
                    },
                    {
                        name: '总分',
                        type: 'line',
                        data: data.totalScores,
                        smooth: true,
                        symbol: 'diamond',
                        symbolSize: 8,
                        lineStyle: {
                            width: 2,
                            type: 'dashed',
                            color: '#FFB800'
                        },
                        itemStyle: {
                            color: '#FFB800',
                            borderColor: '#fff',
                            borderWidth: 2
                        },
                        emphasis: {
                            itemStyle: {
                                color: '#FF5722',
                                borderColor: '#fff',
                                borderWidth: 3
                            }
                        },
                        animationDuration: 1800,
                        animationEasing: 'cubicOut'
                    }
                ],
                animationDuration: 1500,
                animationEasing: 'cubicOut'
            };

            myChart.setOption(option);

            // 响应窗口大小变化
            window.addEventListener('resize', function() {
                myChart.resize();
            });
        }
        </c:if>
    </script>
</body>
</html>
