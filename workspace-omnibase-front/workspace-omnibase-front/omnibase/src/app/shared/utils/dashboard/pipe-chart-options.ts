import { ColorSheme } from "../color/color-scheme";
const color = new ColorSheme();
export class PipeChartOptions {
  optionsConfig: Highcharts.Options = {
    exporting: {
      enabled: true
    },
    navigation: {
      buttonOptions: {
        enabled: false,
      },
    },
    colors: color.COLOR_SCHEME,
    chart: {
      plotShadow: false,
      type: 'pie',
      events: {
        render: function () {
          let chart: any = this,
            sum = 0;

          if (chart.textGroup) {
            chart.textGroup.destroy();
            chart.textGroup = undefined;
          }

          chart.textGroup = chart.renderer.g('textGroup').add().toFront();
          chart.series[0].data.forEach(function (value: any) {
            sum += value.y;
          });
          let sumDisplay = '';
          if (sum >= 1000000000) {
            sumDisplay =
              (sum / 1000000000).toFixed(1).replace(/\.0$/, '') + 'G';
          } else if (sum >= 1000000) {
            sumDisplay = (sum / 1000000).toFixed(1).replace(/\.0$/, '') + 'M';
          } else if (sum >= 1000) {
            sumDisplay = (sum / 1000).toFixed(1).replace(/\.0$/, '') + 'k';
          } else {
            sumDisplay = sum.toString();
          }

          var customText = (chart.myCustomText = chart.renderer
            .text(sumDisplay, chart.plotWidth / 2, chart.plotHeight / 1.9)
            .css({
              fontSize: '1.6rem',
              fontFamily: 'Helvetica,Arial, sans-serif',
              fontWeight: '600',
              color: '#333333',
            })
            .add(chart.textGroup));
          let boxWidth = customText.getBBox().width;
          let boxHeight = customText.getBBox().height;
          // round number to one decimal
          boxWidth = Math.round(boxWidth * 10000) / 10000;
          boxHeight = Math.round(boxHeight * 10000) / 10000;
          chart.textGroup.translate(-(boxWidth - 16) / 2, boxHeight / 2);
        },
      },
    },
    title: {
      text: '',
      align: 'center',
      verticalAlign: 'middle',
      y: 20,
      x: 0,
      style: {
        fontSize: '1.6rem',
        fontWeight: 'bold',
        fontFamily: 'Helvetica,Arial, sans-serif',
      },
    },
    legend: {
      enabled: true,
      align: 'right',
      layout: 'vertical',
      alignColumns: false,
      squareSymbol: true,
      symbolHeight: 8,

      verticalAlign: 'middle', // alignement vertical, peut être 'top', 'middle' ou 'bottom'
    //  x: -100, // décale la légende de 100px vers la gauche

      itemStyle: {
        fontWeight: '400',
        textOverflow: 'ellipsis',
        fontSize: '.7rem',
        useHTML: true,
       // width:100
      },
    },
    credits: {
      enabled: false,
    },
    tooltip: {
      headerFormat: '',
      pointFormat: '{point.name} : {point.y} | <b>{point.percentage:.1f}%</b>',
    },
    accessibility: {
      point: {
        valueSuffix: '%',
      },
    },
    plotOptions: {
      pie: {
        allowPointSelect: false,
        cursor: 'pointer',
        dataLabels: {
          enabled: true,
        },
        showInLegend: true,
      },
    },
    series: [
      {
        name: '',
        type: 'pie',
        size: '110%',
        innerSize: '60%',
        data: [],
      },
    ]
    
  };

}

