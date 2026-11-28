let products = [];
let cart = [];
const money = n => '₹' + Number(n).toFixed(2);
const $ = id => document.getElementById(id);
async function loadProducts(){
  try { const r=await fetch('/api/products'); if(!r.ok) throw new Error('Could not load products'); products=await r.json(); const select=$('productSelect'); select.innerHTML='<option value="">Choose a dress / product</option>';
    products.forEach(p=>{const o=document.createElement('option');o.value=p.id;o.textContent=`${p.name} (${p.productCode}) — ${money(p.sellingPrice)} — Stock: ${p.stockQuantity}`;select.appendChild(o);});
  } catch(e){showMessage(e.message,'error');}
}
function selectedProduct(){return products.find(p=>String(p.id)===$('productSelect').value);}
function updateInfo(){const p=selectedProduct();$('productInfo').textContent=p?`Code: ${p.productCode}  |  Price: ${money(p.sellingPrice)}  |  Available stock: ${p.stockQuantity}`:'Select a product to see its code, price and available stock.';}
function renderCart(){const body=$('cartRows');body.innerHTML='';if(!cart.length){body.innerHTML='<tr><td colspan="6" class="empty">No products added to this bill.</td></tr>';}
 cart.forEach((item,index)=>{const tr=document.createElement('tr');[item.name,item.productCode,money(item.sellingPrice),item.quantity,money(item.sellingPrice*item.quantity)].forEach(v=>{const td=document.createElement('td');td.textContent=v;tr.appendChild(td);});const td=document.createElement('td');const b=document.createElement('button');b.className='remove';b.textContent='Remove';b.onclick=()=>{cart.splice(index,1);renderCart();};td.appendChild(b);tr.appendChild(td);body.appendChild(tr);});
 const subtotal=cart.reduce((s,p)=>s+p.sellingPrice*p.quantity,0);const percent=Number($('discount').value)||0;const disc=subtotal*percent/100;$('subtotal').textContent=money(subtotal);$('discountAmount').textContent='- '+money(disc);$('grandTotal').textContent=money(subtotal-disc);
}
function showMessage(text,type){$('message').textContent=text;$('message').className='message '+(type||'');}
$('productSelect').addEventListener('change',updateInfo);$('discount').addEventListener('change',renderCart);
$('addItem').addEventListener('click',()=>{const p=selectedProduct();const q=Number($('quantity').value);if(!p)return showMessage('Please select a product.','error');if(!Number.isInteger(q)||q<1)return showMessage('Enter a valid quantity.','error');const inCart=cart.find(x=>x.id===p.id);const already=inCart?inCart.quantity:0;if(already+q>p.stockQuantity)return showMessage(`Only ${p.stockQuantity} unit(s) are available for ${p.name}.`,'error');if(inCart)inCart.quantity+=q;else cart.push({...p,quantity:q});$('quantity').value=1;showMessage('Product added to bill.','success');renderCart();});
$('completePayment').addEventListener('click',async()=>{if(!cart.length)return showMessage('Add at least one product before payment.','error');const button=$('completePayment');button.disabled=true;button.textContent='Processing...';
 try{const payload={customerName:$('customerName').value,customerPhone:$('customerPhone').value,discountPercent:Number($('discount').value),paymentMethod:$('paymentMethod').value,items:cart.map(x=>({productId:x.id,quantity:x.quantity}))};const response=await fetch('/api/bills',{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify(payload)});const data=await response.json();if(!response.ok)throw new Error(data.message||'Could not complete bill');showMessage('Payment saved. Stock updated. Opening receipt...','success');window.location.href=data.redirectUrl;
 }catch(e){showMessage(e.message,'error');button.disabled=false;button.textContent='Complete payment & generate receipt';await loadProducts();updateInfo();}});
loadProducts();renderCart();
