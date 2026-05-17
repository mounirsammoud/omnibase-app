import { ColorSheme } from "../color/color-scheme";
const color = new ColorSheme();
export class BarChartOptions {
  optionsConfig: Highcharts.Options = {
    chart: {
      
      type: 'bar',
      animation: {
        duration: 500
      },
      marginRight: 50,
    },
 //   colors: color.COLOR_SCHEME,
    title: {
      text: '',
      align: 'left'
    },
    xAxis: {
      type: 'category',
      title: {
        text: ''
      },
      categories: [],

    },
    yAxis: {
      opposite: true,
      tickPixelInterval: 150,
      title: {
        text: '',
        align: 'high'
      },
      min: 0,
      grid: {
        enabled: false,
        borderWidth: 0,
      },
      gridLineDashStyle: 'Dash',
      labels: {
        enabled: true,
        overflow: 'justify'
      },
      gridLineWidth: 0
    },

    legend: {
      enabled: false,
      layout: 'vertical',
      align: 'right',
      verticalAlign: 'middle',
      borderWidth: 0
    },
    plotOptions: {
      bar: {
        dataLabels: {
          enabled: true
        },
      pointWidth:13
      },
    },

    tooltip: {
      valueSuffix: ''
    },
 
    credits: {
      enabled: false
    },
    series: [
      {
        type: 'bar',
        name: '',
        // Vous définissez ici les valeurs pour chaque fruit
        data: [
        ]
      }
    ],

    responsive: {
      rules: [
        {
          condition: {
            maxWidth: 500,
          },
          chartOptions: {
            legend: {
              layout: 'horizontal',
              align: 'center',
              verticalAlign: 'bottom',
            },
          },
        },
      ],
    },
  }
}

