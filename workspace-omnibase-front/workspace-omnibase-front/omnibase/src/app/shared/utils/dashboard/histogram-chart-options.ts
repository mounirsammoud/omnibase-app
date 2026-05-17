import { ColorSheme } from "../color/color-scheme";
const color = new ColorSheme();
export class HistogramChartOptions {

  optionsConfig: Highcharts.Options = {
    exporting: {
      enabled: true
    },
    chart: {
      type: '',
    },
    title: {
      text: '',
    },
    legend: {
      enabled: true,
    },
    colors: color.COLOR_SCHEME,
    plotOptions: {
      column: {
        dataLabels: {
          enabled: true,
          y: -20,
          verticalAlign: 'top'
        },
        pointWidth: 50,
        pointPadding: 20.5
      },
      line: {
        zIndex: 9999,
        lineWidth: 3,
        marker: {
          animation: false,
          enabled: true,
          fillColor: '#ffffff',
          lineColor: '#492191',
          lineWidth: 2,
        },
      } as any
    },
    credits: {
      enabled: false,
    },
    xAxis: {
      categories: [],
      crosshair: true,
      labels: {
        enabled: false
      }
    },
    yAxis: {
      min: 0,
      title: { text: '' },
      gridLineDashStyle: 'DashDot',
      labels: {
        enabled: true,
      },
    },
    tooltip: {
      headerFormat: '<span style="font-size:.9rem;"></span><table>',
      pointFormat:
        '<tr><td style="color:{series.color};padding:0; font-size:.8rem;">{series.name}: </td>' +
        '<td style="padding:0; padding-left : .5rem; font-size:.8rem;"><b>{point.y}</b></td></tr>',
      footerFormat: '</table>',
      shared: true,
      useHTML: true,
      enabled: true
    },

    series: [
    ],
  };

}

